package tarefa2;

import java.util.Random;

/**
 * Classe Filosofo
 * ----------------
 * 
 * Esta classe representa um filósofo do problema clássico
 * "Jantar dos Filósofos".
 * 
 * Cada filósofo é uma thread independente, ou seja,
 * todos executam concorrentemente.
 * 
 * O comportamento do filósofo segue um ciclo contínuo:
 * 1. Pensar
 * 2. Tentar comer
 * 3. Comer
 * 
 * Nesta Tarefa 2, o deadlock é prevenido através da
 * alteração da ordem de aquisição dos garfos para um
 * único filósofo.
 * 
 * Além disso, esta versão foi instrumentada para coletar
 * métricas de desempenho exigidas pelo enunciado.
 */
public class Filosofo extends Thread {

    /* ===================== IDENTIFICAÇÃO ===================== */

    // Identificador lógico do filósofo (0 a N-1)
    private final int id;

    /* ===================== RECURSOS COMPARTILHADOS ===================== */

    // Referências aos dois garfos que este filósofo pode utilizar
    private final Garfo primeiroGarfo;
    private final Garfo segundoGarfo;

    /* ===================== CONTROLE DE TEMPO ===================== */

    // Tempo inicial do experimento (passado pelo método main)
    private final long inicioExecucao;

    // Duração total do experimento (5 minutos)
    private final long tempoExecucao;

    /* ===================== GERADOR DE ALEATORIEDADE ===================== */

    // Utilizado para simular tempos aleatórios de pensar e comer
    private final Random random = new Random();

    /* ===================== MÉTRICAS COLETADAS ===================== */

    // Quantidade total de vezes que o filósofo conseguiu comer
    private int vezesQueComeu = 0;

    // Soma de todos os tempos de espera antes de conseguir comer
    private long tempoTotalEspera = 0;

    // Quantidade de tentativas de comer realizadas
    private int tentativasDeComer = 0;

    /**
     * Construtor do filósofo.
     * 
     * Aqui ocorre uma das partes mais importantes da Tarefa 2:
     * a definição da ordem de aquisição dos garfos.
     *
     * @param id Identificador do filósofo
     * @param garfoEsquerdo Garfo à esquerda
     * @param garfoDireito Garfo à direita
     * @param totalFilosofos Número total de filósofos
     * @param inicioExecucao Tempo inicial do experimento
     * @param tempoExecucao Duração total do experimento
     */
    public Filosofo(
            int id,
            Garfo garfoEsquerdo,
            Garfo garfoDireito,
            int totalFilosofos,
            long inicioExecucao,
            long tempoExecucao
    ) {

        this.id = id;
        this.inicioExecucao = inicioExecucao;
        this.tempoExecucao = tempoExecucao;

        /*
         * ===================== PREVENÇÃO DE DEADLOCK =====================
         *
         * No problema clássico, o deadlock ocorre porque todos os filósofos
         * tentam pegar primeiro o garfo esquerdo e depois o direito,
         * criando uma espera circular.
         *
         * Para evitar isso, nesta solução:
         * - Todos os filósofos, exceto o último, pegam primeiro
         *   o garfo esquerdo e depois o direito.
         * - O último filósofo faz o inverso.
         *
         * Com isso, a condição de espera circular é quebrada,
         * tornando o deadlock impossível.
         */
        if (id == totalFilosofos - 1) {
            this.primeiroGarfo = garfoDireito;
            this.segundoGarfo = garfoEsquerdo;
        } else {
            this.primeiroGarfo = garfoEsquerdo;
            this.segundoGarfo = garfoDireito;
        }
    }

    /**
     * Método principal da thread.
     * 
     * O filósofo executa seu ciclo enquanto o tempo
     * total do experimento não for atingido.
     */
    @Override
    public void run() {
        try {
            while (System.currentTimeMillis() - inicioExecucao < tempoExecucao) {
                pensar();
                comer();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Simula o filósofo pensando.
     * 
     * O tempo de pensamento é aleatório entre
     * 1 e 3 segundos, conforme o enunciado.
     */
    private void pensar() throws InterruptedException {
        System.out.println("[Filósofo " + id + "] começou a pensar");
        Thread.sleep(1000 + random.nextInt(2000));
    }

    /**
     * Simula o processo de tentar comer.
     * 
     * Este método é responsável por:
     * - Registrar o tempo de espera
     * - Contabilizar tentativas
     * - Incrementar o número de refeições
     */
    private void comer() throws InterruptedException {

        // Marca o momento em que o filósofo tenta comer
        long inicioTentativa = System.currentTimeMillis();
        tentativasDeComer++;

        System.out.println("[Filósofo " + id + "] tentou pegar o primeiro garfo");

        // Aquisição do primeiro garfo
        synchronized (primeiroGarfo) {

            System.out.println("[Filósofo " + id + "] pegou o primeiro garfo");

            // Aquisição do segundo garfo
            synchronized (segundoGarfo) {

                // Marca o momento em que o filósofo efetivamente começa a comer
                long fimTentativa = System.currentTimeMillis();

                // Tempo de espera = tempo até conseguir os dois garfos
                tempoTotalEspera += (fimTentativa - inicioTentativa);

                System.out.println("[Filósofo " + id + "] pegou o segundo garfo e começou a comer");

                // Contabiliza uma refeição concluída
                vezesQueComeu++;

                // Simula o tempo de alimentação (1 a 3 segundos)
                Thread.sleep(1000 + random.nextInt(2000));

                System.out.println("[Filósofo " + id + "] terminou de comer e soltou os garfos");
            }
        }
    }

    /* ===================== MÉTODOS DE ACESSO ÀS MÉTRICAS ===================== */

    public int getFilosofoId() {
        return id;
    }

    public int getVezesQueComeu() {
        return vezesQueComeu;
    }

    /**
     * Retorna o tempo médio de espera para comer.
     */
    public double getTempoMedioEspera() {
        if (tentativasDeComer == 0) return 0;
        return (double) tempoTotalEspera / tentativasDeComer;
    }
}
