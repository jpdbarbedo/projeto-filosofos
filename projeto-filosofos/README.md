 # Jantar dos Filósofos – Programação Paralela

 Este projeto implementa e compara diferentes soluções para o problema clássico do **Jantar dos Filósofos**, utilizando Java e conceitos de programação concorrente. O trabalho foi desenvolvido de forma incremental, abordando desde uma implementação básica até soluções mais robustas que evitam deadlock e starvation.

 As soluções estão organizadas em tarefas, conforme especificado no enunciado da disciplina.

 ---

 ## 📁 Estrutura do Projeto

 ```
 projeto-filosofos/
 ├── src/
 │   ├── tarefa1/
 │   │   ├── Filosofo.java
 │   │   ├── Garfo.java
 │   │   └── JantarDosFilosofos.java
 │   ├── tarefa2/
 │   │   ├── Filosofo.java
 │   │   ├── Garfo.java
 │   │   └── JantarDosFilosofos.java
 │   ├── tarefa3/
 │   │   ├── Filosofo.java
 │   │   ├── Garfo.java
 │   │   └── JantarDosFilosofos.java
 │   └── tarefa4/
 │       ├── Filosofo.java
 │       ├── Mesa.java
 │       └── JantarDosFilosofos.java
 ├── RELATORIO.md
 └── README.md
 ```

 ### Descrição das tarefas

 * **Tarefa 1**: Implementação básica sem prevenção de deadlock (solução ingênua).
 * **Tarefa 2**: Prevenção de deadlock por alteração da ordem de aquisição dos garfos.
 * **Tarefa 3**: Solução utilizando semáforos para controle de concorrência.
 * **Tarefa 4**: Solução baseada em monitores, com controle centralizado e fairness.

 ---

 Requisitos do Ambiente

 * Java JDK 17 ou superior (compatível com Temurin / OpenJDK)
 * Terminal ou prompt de comando

 Verificação da instalação do Java:

 ```bash
 javac -version
 java -version
 ```

 ---

 Instruções de Compilação

 A compilação deve ser feita a partir da pasta raiz do projeto (`projeto-filosofos`).

 ### Compilar uma tarefa específica

 Exemplo para a **Tarefa 2**:

 ```bash
 javac src/tarefa2/*.java
 ```

 O mesmo padrão pode ser utilizado para as demais tarefas, substituindo o nome da pasta.

 ---

 Instruções de Execução

 Após a compilação, execute a tarefa desejada utilizando o comando `java`, informando o classpath correto.

 ### Executar a Tarefa 2

 ```bash
 java -cp src tarefa2.JantarDosFilosofos
 ```

 ### Executar a Tarefa 3

 ```bash
 java -cp src tarefa3.JantarDosFilosofos
 ```

 ### Executar a Tarefa 4

 ```bash
 java -cp src tarefa4.JantarDosFilosofos
 ```

 > Observação: a Tarefa 1 pode entrar em deadlock durante a execução. Isso é esperado e faz parte do objetivo da implementação.

 ---

 Como Executar os Testes

 Os testes consistem na execução contínua de cada solução por um período definido, conforme o enunciado da atividade.

 ### Procedimento adotado

 1. Compilar a tarefa desejada
 2. Executar o programa
 3. Aguardar o tempo mínimo de execução:

    * Tarefa 2, 3 e 4: **5 minutos**
 4. Ao final da execução, observar no terminal:

    * Número de refeições por filósofo
    * Tempo médio de espera
    * Coeficiente de variação (fairness)

 As métricas são exibidas automaticamente ao final da execução do programa.

 ---

 Relatório

 A análise completa dos resultados, bem como a comparação entre as soluções das Tarefas 2, 3 e 4, está disponível no arquivo:

 ```
 RELATORIO.md
 ```

 Esse relatório contém introdução teórica, metodologia, resultados, análise crítica e conclusão.

 ---

 Observações Finais:

 Este projeto tem caráter acadêmico e foi desenvolvido com foco na compreensão dos mecanismos de sincronização em sistemas concorrentes, priorizando clareza, correção e aderência aos requisitos do problema proposto.
