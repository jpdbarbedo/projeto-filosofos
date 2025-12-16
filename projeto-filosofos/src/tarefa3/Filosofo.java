package tarefa3;

import java.util.Random;
import java.util.concurrent.Semaphore;

/**
 * Representa um filósofo no problema do Jantar dos Filósofos.
 * 
 * Cada filósofo é uma thread independente que alterna entre
 * pensar e comer.
 * 
 * Nesta Tarefa 3, o controle de concorrência é feito com SEMÁFOROS:
 * - Um semáforo global limita quantos filósofos podem tentar comer
 * - Cada garfo possui seu próprio semáforo binário
 * 
 * Esta versão já inclui:
 * - Controle correto de encerramento da thread
 * - Coleta de métricas de execução
 */
public class Filosofo extends Thread {

    private final int id;
    private final Garfo garfoEsquerdo;
    private final Garfo garfoDireito;
    private final Semaphore semaforoGlobal;

    private final Random random = new Random();

    // Métricas
    private int vezesQueComeu = 0;
    private long tempoTotalEspera = 0;

    // Flag que controla a execução da thread
    // volatile garante que alterações sejam vistas por outras threads
    private volatile boolean executando = true;

    public Filosofo(int id, Garfo esquerdo, Garfo direito, Semaphore semaforoGlobal) {
        this.id = id;
        this.garfoEsquerdo = esquerdo;
        this.garfoDireito = direito;
        this.semaforoGlobal = semaforoGlobal;
    }

    @Override
    public void run() {
        try {
            // A thread roda enquanto a flag estiver ativa
            while (executando) {
                pensar();
                comer();
            }
        } catch (InterruptedException e) {
            // Interrupção esperada quando o sistema for encerrado
        }
    }

    /**
     * Simula o tempo de pensamento do filósofo.
     * 
     * Não envolve recursos compartilhados,
     * portanto não precisa de sincronização.
     */
    private void pensar() throws InterruptedException {
        log("começou a pensar");
        Thread.sleep(1000 + random.nextInt(2000));
    }

    /**
     * Simula a tentativa de comer.
     * 
     * O filósofo:
     * 1. Solicita permissão ao semáforo global
     * 2. Pega os dois garfos
     * 3. Come
     * 4. Libera os garfos e o semáforo
     */
    private void comer() throws InterruptedException {

        long inicioEspera = System.currentTimeMillis();

        log("solicitando permissão ao semáforo global");
        semaforoGlobal.acquire();

        try {
            log("tentando pegar o garfo esquerdo");
            garfoEsquerdo.pegar();

            log("tentando pegar o garfo direito");
            garfoDireito.pegar();

            long fimEspera = System.currentTimeMillis();
            tempoTotalEspera += (fimEspera - inicioEspera);

            log("começou a comer");
            vezesQueComeu++;

            Thread.sleep(1000 + random.nextInt(2000));

            log("terminou de comer");

        } finally {
            // Liberação sempre garantida
            garfoDireito.soltar();
            garfoEsquerdo.soltar();
            semaforoGlobal.release();
        }
    }

    /**
     * Solicita o encerramento controlado da thread.
     */
    public void parar() {
        executando = false;
        this.interrupt();
    }

    // ===== MÉTODOS DE MÉTRICAS =====

    public int getFilosofoId() {
        return id;
    }

    public int getVezesQueComeu() {
        return vezesQueComeu;
    }

    public double getTempoMedioEspera() {
        if (vezesQueComeu == 0) return 0;
        return (double) tempoTotalEspera / vezesQueComeu;
    }

    private void log(String msg) {
        System.out.println("[Filósofo " + id + "] " + msg);
    }
}
