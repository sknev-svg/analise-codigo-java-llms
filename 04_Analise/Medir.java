import com.sun.source.tree.*;
import com.sun.source.util.*;
import javax.lang.model.element.Modifier;
import javax.tools.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.io.*;

public class Medir extends TreeScanner<Void, Integer> {
    int nodes, depth, types, methods, publicMethods, peak;
    String owner, prefix;
    PrintWriter typeOutput, methodOutput;

    @Override public Void scan(Tree node, Integer level) {
        if (node == null) return null;
        nodes++;
        depth = Math.max(depth, level);
        return super.scan(node, level + 1);
    }

    @Override public Void visitClass(ClassTree type, Integer level) {
        types++;
        String previous = owner;
        owner = previous == null ? type.getSimpleName().toString() : previous + "." + type.getSimpleName();
        int declared = 0, visible = 0;
        for (Tree member : type.getMembers()) {
            if (member instanceof MethodTree m && m.getReturnType() != null) {
                declared++;
                if (m.getModifiers().getFlags().contains(Modifier.PUBLIC)) visible++;
            }
        }
        methods += declared;
        publicMethods += visible;
        typeOutput.println(prefix + ";" + owner + ";" + type.getKind() + ";" + declared + ";" + visible);
        super.visitClass(type, level);
        owner = previous;
        return null;
    }

    @Override public Void visitMethod(MethodTree m, Integer level) {
        if (m.getBody() != null) {
            Decisions decisions = new Decisions();
            decisions.scan(m.getBody(), null);
            int cc = 1 + decisions.count;
            peak = Math.max(peak, cc);
            methodOutput.println(prefix + ";" + owner + ";" + m.getName() + ";" + cc);
        }
        return super.visitMethod(m, level);
    }

    static class Decisions extends TreeScanner<Void, Void> {
        int count;
        @Override public Void scan(Tree node, Void unused) {
            if (node == null) return null;
            switch (node.getKind()) {
                case IF, FOR_LOOP, ENHANCED_FOR_LOOP, WHILE_LOOP, DO_WHILE_LOOP,
                     CATCH, CONDITIONAL_EXPRESSION, CONDITIONAL_AND, CONDITIONAL_OR -> count++;
                case CASE -> count += ((CaseTree)node).getExpressions().size();
                default -> { }
            }
            return super.scan(node, unused);
        }
        @Override public Void visitClass(ClassTree nested, Void unused) { return null; }
    }

    public static void main(String[] args) throws Exception {
        var root = Path.of(args[0]);
        var out = root.resolve("05_Resultados");
        Files.createDirectories(out);
        var compiler = ToolProvider.getSystemJavaCompiler();
        var scratch = Files.createTempDirectory("doo-classes");
        try (var files = Files.walk(root.resolve("03_Codigos"));
             var totals = new PrintWriter(out.resolve("Por_arquivo.csv").toFile(), StandardCharsets.UTF_8);
             var byType = new PrintWriter(out.resolve("Por_tipo.csv").toFile(), StandardCharsets.UTF_8);
             var byMethod = new PrintWriter(out.resolve("Por_metodo.csv").toFile(), StandardCharsets.UTF_8);
             var logs = new PrintWriter(out.resolve("Compilacao.txt").toFile(), StandardCharsets.UTF_8)) {
            totals.println("Servico;RF;Arquivo;Nos_AST;Profundidade;Tipos;NOM;NPM;CC_max;Compilou");
            byType.println("Servico;RF;Tipo;Categoria;NOM;NPM");
            byMethod.println("Servico;RF;Tipo;Metodo;CC");
            for (Path p : files.filter(f -> f.toString().endsWith(".java")).sorted().toList()) {
                String rf = p.getParent().getFileName().toString();
                String model = p.getParent().getParent().getFileName().toString();
                var meter = new Medir();
                meter.prefix = model + ";" + rf;
                meter.typeOutput = byType;
                meter.methodOutput = byMethod;
                Path target = Files.createDirectories(scratch.resolve(model).resolve(rf));
                try (var fm = compiler.getStandardFileManager(null, Locale.ROOT, StandardCharsets.UTF_8)) {
                    var units = fm.getJavaFileObjects(p);
                    var options = List.of("--release", "17", "-proc:none", "-classpath", target.toString(), "-d", target.toString());
                    var task = (JavacTask)compiler.getTask(logs, fm, null, options, null, units);
                    for (var unit : task.parse()) meter.scan(unit, 0);
                    logs.println(model + " " + rf + " " + p.getFileName());
                    boolean ok = compiler.getTask(logs, fm, null, options, null, units).call();
                    logs.println(ok ? "OK" : "FALHA");
                    totals.printf("%s;%s;%d;%d;%d;%d;%d;%d;%s%n",meter.prefix,p.getFileName(),meter.nodes,meter.depth,meter.types,meter.methods,meter.publicMethods,meter.peak,ok ? "sim" : "nao");
                }
            }
        } finally {
            try (var walk = Files.walk(scratch)) {
                for (Path path : walk.sorted(Comparator.reverseOrder()).toList()) Files.delete(path);
            }
        }
    }
}
