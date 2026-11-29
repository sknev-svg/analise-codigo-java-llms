# Análise estática de código Java gerado por ChatGPT, Claude e Gemini

Estudo de 90 implementações em Java 17. ChatGPT, Claude e Gemini receberam o mesmo prompt zero-shot com 30 requisitos funcionais do Exercism. A comparação mantém o requisito fixo para examinar como cada serviço organiza o código. O relatório apresenta o método, as seis métricas, os resultados e os limites do estudo. [Ler o relatório em PDF](06_Relatorio/Relatorio.pdf)

## Materiais

- [Requisitos e fontes](01_Requisitos/) — 30 especificações em português, índice de links, enunciados e casos canônicos da revisão utilizada.
- [Prompt utilizado](02_Prompt/Prompt.txt) — mensagem completa com RF01 a RF30.
- [Soluções Java](03_Codigos/) — 30 arquivos por serviço, organizados por requisito.
- [Análise](04_Analise/) — analisador Java, regra do PMD e scripts de comparação e ensaios.
- [Resultados](05_Resultados/) — medidas por arquivo, tipo e método, registros de compilação, ensaios e saídas do PMD e do SonarQube.
- [Projeto LaTeX](06_Relatorio/latex/) — fonte editável do relatório. O documento principal é `main.tex` e o compilador é XeLaTeX.

## Como comparar um requisito

Na normalização de telefone (RF14), a complexidade ciclomática máxima por método foi 9 no ChatGPT, 22 no Claude e 16 no Gemini. Para comparar as decisões de validação, abra o mesmo requisito nos três diretórios. [ChatGPT](03_Codigos/ChatGPT/RF14/) · [Claude](03_Codigos/Claude/RF14/) · [Gemini](03_Codigos/Gemini/RF14/)

## Como reproduzir as medidas locais

Com o JDK 17 e Python 3, execute estes comandos na raiz do repositório. As classes de cada solução são compiladas isoladamente, pois implementações de serviços diferentes podem usar o mesmo nome de classe.

```sh
java 04_Analise/Medir.java .
python3 04_Analise/resumir.py
python3 04_Analise/ensaios.py
```

O primeiro comando compila os 90 códigos e extrai as medidas de AST, complexidade ciclomática e métodos. O segundo resume os resultados e compara os serviços por requisito. O terceiro executa os 14 ensaios de comportamento para cada serviço. Os três comandos gravam os resultados em `05_Resultados/`.

A complexidade cognitiva por método foi medida com PMD 7.10.0. Para repetir a medição em um terminal que tenha o executável `pmd` dessa versão, use o comando abaixo. O PMD retorna código 4 quando encontra métodos que atingem o limiar definido na regra.

```sh
pmd check -d 03_Codigos -R 04_Analise/regra-pmd.xml --use-version java-17 -f xml -r 05_Resultados/PMD/resultado.xml
```

O SonarQube Community Edition 10.6 analisou um projeto por serviço. A pasta de resultados preserva as respostas da API com os totais de cada projeto e os valores por arquivo. A versão do analisador e os critérios de agregação estão no relatório. [Resultados do SonarQube](05_Resultados/SonarQube/)

## Fonte das especificações

Os enunciados e casos canônicos são do Exercism. A pasta de requisitos inclui a licença MIT do projeto e os endereços permanentes de cada exercício. [Revisão do Exercism](https://github.com/exercism/problem-specifications/tree/58a752d5d7678acddf1e8b11009319eaec364520)
