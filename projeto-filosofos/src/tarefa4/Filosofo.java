package tarefa4;

import java.util.Random;

/**
 * Representa um filósofo como uma thread independente.
 * 
 * Nesta tarefa, o filósofo NÃO controla diretamente os garfos.
 * Toda a lógica de sincronização fica centralizada na classe Mesa,
 * que atua como um monitor.
 * 
 * Aqui também são coletadas métricas de execução, da mesma forma
 * que nas Tarefas 2 e 3, para permitir comparação justa.
 */
public class Filosofo extends Thread {

    private final int id;
    private final Mesa mesa;
    private final Random random = new Random();

    // Métricas
    private int vezesQueComeu = 0;
    private long tempoTotalEspera = 0;

    // Controle de execução da thread
    private volatile boolean executando = true;

    public Filosofo(int id, Mesa mesa) {
        this.id = id;
        this.mesa = mesa;
    }

    @Override
    public void run() {
        try {
            while (executando) {
                pensar();
                comer();
            }
        } catch (InterruptedException e) {
            // Encerramento controlado da thread
        }
    }

    /**
     * Simula o tempo de pensamento do filósofo.
     * 
     * O tempo é aleatório entre 1 e 3 segundos,
     * conforme especificado no enunciado.
     */
    private void pensar() throws InterruptedException {
        log("começou a pensar");
        Thread.sleep(1000 + random.nextInt(2000));
    }

    /**
     * Solicita à Mesa permissão para comer.
     * 
     * O tempo de espera é medido desde o momento
     * em que o filósofo fica faminto até começar a comer.
     */
    private void comer() throws InterruptedException {

        long inicioEspera = System.currentTimeMillis();

        mesa.pegarGarfos(id);

        long fimEspera = System.currentTimeMillis();
        tempoTotalEspera += (fimEspera - inicioEspera);

        log("começou a comer");
        vezesQueComeu++;

        Thread.sleep(1000 + random.nextInt(2000));

        mesa.soltarGarfos(id);
        log("terminou de comer");
    }

    /**
     * Solicita o encerramento da thread.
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
