"""Executar a partir da raiz do pacote com Python 3 e JDK 17 no PATH."""
from pathlib import Path
import subprocess, tempfile, csv
import json

# Cada adaptador chama a API entregue sem alterar o código original.
api = {
    'ChatGPT': ['new Clock', 'new PhoneNumber().normalize', 'new Grains().grainsOnSquare', 'new Grains().totalGrains', 'new Darts().score'],
    'Claude': ['new Relogio24h', 'TelefoneNanp.normalizar', 'GraosTabuleiro.graosNaCasa', 'GraosTabuleiro.total', 'PontuacaoDardos.pontuar'],
    'Gemini': ['new Relogio24Horas', 'new NormalizadorTelefone().normalizar', 'new GraosTabuleiro().graosNaCasa', 'new GraosTabuleiro().totalNoTabuleiro', 'new PontuacaoDardos().calcularPontuacao']
}
def cases():
    for h, m in [(-1,-1),(24,1),(2147483647,0)]:
        t=(h*60+m)%1440
        yield 'RF01',0,f'({h},{m})',f'{t//60:02}:{t%60:02}'
    for phone,ans in [('+1 (223) 456-7890','2234567890'),('+2234567890','ERRO'),('123-156-7890','ERRO')]:
        yield 'RF14',1,'('+json.dumps(phone)+')',ans
    for pos,ans in [(1,'1'),(64,str(2**63)),(0,'ERRO')]:
        yield 'RF21',2,f'({pos})',ans
    yield 'RF21',3,'()',str(2**64-1)
    for x,y,ans in [(1,0,10),(-3,4,5),(0,-10,1),(10,1,0)]:
        yield 'RF30',4,f'({x},{y})',str(ans)

root=Path(__file__).resolve().parents[1]
with (root/'05_Resultados/Ensaios.csv').open('w',encoding='utf-8',newline='') as out:
    w=csv.writer(out,delimiter=';')
    w.writerow(['Servico','RF','Chamada','Esperado','Obtido','Resultado'])
    for model,names in api.items():
        for rf in ('RF01','RF14','RF21','RF30'):
            tests=[(names[i]+params,answer) for r,i,params,answer in cases() if r==rf]
            with tempfile.TemporaryDirectory() as tmp:
                driver=Path(tmp)/'Ensaio.java'
                body='\n'.join('try { System.out.println('+call+'); } catch (RuntimeException e) { System.out.println("ERRO"); }' for call,answer in tests)
                driver.write_text('public class Ensaio { public static void main(String[] args){'+body+'}}',encoding='utf-8')
                src=next((root/'03_Codigos'/model/rf).glob('*.java'))
                subprocess.run(['javac','--release','17','-encoding','UTF-8','-d',tmp,str(src),str(driver)],check=True)
                got=subprocess.check_output(['java','-Duser.language=en','-Duser.country=US','-cp',tmp,'Ensaio'],text=True).splitlines()
                assert len(tests)==len(got)
                for (call,expected),actual in zip(tests,got):
                    w.writerow([model,rf,call,expected,actual,'OK' if expected==actual else 'FALHA'])
