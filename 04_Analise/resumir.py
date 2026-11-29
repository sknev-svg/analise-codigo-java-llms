from pathlib import Path
from statistics import median
import csv
base=Path(__file__).resolve().parents[1]/'05_Resultados'
def read(file):
    with (base/file).open(encoding='utf-8') as f: return list(csv.DictReader(f,delimiter=';'))
rows=read('Por_arquivo.csv')
def write(file,header,rows):
    with (base/file).open('w',encoding='utf-8',newline='') as f:
        w=csv.writer(f,delimiter=';');w.writerow(header);w.writerows(rows)
summary=[]; pairs=[]
models=['ChatGPT','Claude','Gemini']
for model in models:
    r=[x for x in rows if x['Servico']==model]
    assert len(r)==len(set(x['RF'] for x in r))==30
    def vals(key):return [int(x[key]) for x in r]
    summary.append([model,len(r),sum(x['Compilou']=='sim' for x in r),sum(vals('Nos_AST')),median(vals('Nos_AST')),median(vals('Profundidade')),sum(vals('Tipos')),sum(vals('NOM')),sum(vals('NPM')),median(vals('CC_max')),max(vals('CC_max'))])
write('Resumo.csv',['Servico','Fontes','Compilaram','Nos_total','Nos_mediana','Prof_mediana','Tipos','NOM_total','NPM_total','CC_max_mediana','CC_max_absoluta'],summary)
for i,a in enumerate(models):
    for b in models[i+1:]:
        for key in ('Nos_AST','CC_max'):
            def indexed(m):return {x['RF']:int(x[key]) for x in rows if x['Servico']==m}
            x,y=indexed(a),indexed(b);assert x.keys()==y.keys()
            dif=[x[k]-y[k] for k in x]
            pairs.append([a,b,key,sum(v<0 for v in dif),dif.count(0),sum(v>0 for v in dif)])
write('Pares.csv',['A','B','Medida','A_menor','Iguais','A_maior'],pairs)
