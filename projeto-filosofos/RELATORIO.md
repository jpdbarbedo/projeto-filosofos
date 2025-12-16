RELATÓRIO COMPARATIVO – JANTAR DOS FILÓSOFOS
João Paulo Domingos Barbêdo / JC3034283

1. Introdução
O problema do Jantar dos Filósofos é um exemplo clássico da computação concorrente, amplamente utilizado para ilustrar os desafios envolvidos no compartilhamento de recursos entre múltiplas threads. A situação retrata um conjunto de filósofos que alternam entre pensar e comer, sendo que, para se alimentar, cada um precisa acessar dois recursos compartilhados (garfos). Apesar da simplicidade do cenário, o problema expõe questões fundamentais como deadlock, starvation e fairness.
Neste trabalho, o problema foi abordado de forma progressiva por meio de quatro tarefas. A Tarefa 1 apresenta uma implementação básica, sem qualquer mecanismo de prevenção, cujo objetivo é evidenciar a ocorrência de deadlock. A partir dessa base, foram desenvolvidas três soluções corretivas: a Tarefa 2, baseada na prevenção de deadlock por ordenação dos recursos; a Tarefa 3, utilizando semáforos; e a Tarefa 4, que emprega monitores com controle centralizado e garantia de fairness.
O foco principal deste relatório é a comparação das soluções das Tarefas 2, 3 e 4, analisando seu comportamento a partir de métricas coletadas durante a execução prática dos programas.

2. Visão Geral da Tarefa 1 (Base Conceitual)
A Tarefa 1 implementa o problema do Jantar dos Filósofos de maneira direta, em que todos os filósofos seguem a mesma ordem para pegar os garfos: primeiro o garfo esquerdo e, em seguida, o garfo direito. Essa abordagem satisfaz todas as condições clássicas necessárias para a ocorrência de deadlock, especialmente a espera circular.
Durante a execução, é possível observar situações em que cada filósofo consegue obter apenas um garfo e permanece bloqueado indefinidamente aguardando o outro, fazendo com que o sistema como um todo pare de progredir. Dessa forma, a Tarefa 1 cumpre um papel essencial de demonstração do problema, mas não foi submetida à coleta de métricas prolongadas, uma vez que seu objetivo não é desempenho ou estabilidade, e sim evidenciar a limitação da abordagem ingênua.

3. Metodologia
As soluções das Tarefas 2, 3 e 4 foram executadas sob as mesmas condições experimentais, garantindo uma comparação justa entre elas. Cada solução foi executada por um período contínuo de cinco minutos.
As principais configurações adotadas foram:
Número de filósofos: 5
Tempo de pensar: aleatório entre 1 e 3 segundos
Tempo de comer: aleatório entre 1 e 3 segundos
Ambiente de execução: Java (OpenJDK/Temurin)
Durante a execução, o próprio sistema registrou informações necessárias para o cálculo das métricas analisadas neste relatório, incluindo o número de refeições realizadas por cada filósofo, o tempo médio de espera entre tentativas de comer e a distribuição das oportunidades de acesso aos recursos.

4. Resultados
4.1 Número total de refeições

| Tarefa   | Filósofo 0 | Filósofo 1 | Filósofo 2 | Filósofo 3 | Filósofo 4 |
|:---------|-----------:|-----------:|-----------:|-----------:|-----------:|
| Tarefa 2 | 51         | 56         | 59         | 62         | 51         |
| Tarefa 3 | 22         | 22         | 22         | 21         | 22         |
| Tarefa 4 | 19         | 19         | 19         | 20         | 19         |


A evidencia que a Tarefa 2 apresenta maior throughput, permitindo que os filósofos comam mais vezes ao longo do período de execução. Já as Tarefas 3 e 4 apresentam valores mais baixos e próximos entre si, reflexo de mecanismos de controle mais rigorosos.

4.2 Tempo médio de espera

| Filósofo | Tarefa 2 (ms) | Tarefa 3 (ms) | Tarefa 4 (ms) |
|---------:|--------------:|--------------:|--------------:|
| 0        | 2100,47       | 1249,50       | 2165,84       |
| 1        | 1415,02       | 1232,36       | 2247,26       |
| 2        | 1138,20       | 1534,95       | 1993,21       |
| 3        | 908,37        | 1592,48       | 1953,30       |
| 4        | 1930,25       | 1126,14       | 2119,47       |



Observa-se que a Tarefa 3 apresenta, de forma geral, os menores tempos médios de espera, resultado direto do uso de um semáforo global que limita o número de filósofos competindo simultaneamente pelos garfos. A Tarefa 4, por sua vez, apresenta tempos mais elevados, consequência do controle centralizado e da priorização da justiça.




4.3 Distribuição justa de oportunidades (Fairness)

| Solução  | Coeficiente de Variação |
|----------|-------------------------|
| Tarefa 2 | 0,078                   |
| Tarefa 3 | 0,018                   |
| Tarefa 4 | 0,021                   |



Quanto menor o coeficiente de variação, mais equilibrada é a distribuição das refeições entre os filósofos. Nesse aspecto, as Tarefas 3 e 4 apresentam resultados significativamente melhores do que a Tarefa 2, indicando menor risco de starvation.

5. Análise Comparativa

A comparação entre as soluções evidencia diferentes compromissos de projeto. A Tarefa 2 se destaca pelo alto desempenho e simplicidade, mas não garante justiça total. A Tarefa 3 apresenta um bom equilíbrio entre controle e desempenho, reduzindo significativamente a desigualdade entre os filósofos. Já a Tarefa 4 prioriza a correção e a previsibilidade, garantindo ausência de deadlock e starvation, ao custo de maior complexidade e menor throughput.

6. Conclusão

O estudo das diferentes soluções para o problema do Jantar dos Filósofos demonstrou, de forma prática, como as estratégias de sincronização influenciam diretamente o comportamento de sistemas concorrentes. A Tarefa 1 cumpriu seu papel ao evidenciar os riscos de uma abordagem ingênua, enquanto as Tarefas 2, 3 e 4 mostraram diferentes caminhos para lidar com esses desafios.

A Tarefa 2 mostrou-se adequada para cenários em que o desempenho é prioritário e a simplicidade é desejável. A Tarefa 3 apresentou um equilíbrio interessante entre eficiência e justiça, sendo uma alternativa robusta para muitos sistemas concorrentes. Por fim, a Tarefa 4 destacou-se pela garantia explícita de fairness e ausência de starvation, sendo mais indicada para sistemas críticos que exigem comportamento determinístico.
Conclui-se, portanto, que a escolha da solução mais adequada depende diretamente dos requisitos do sistema, reforçando a importância de compreender profundamente os mecanismos de sincronização antes de aplicá-los em ambientes reais.

