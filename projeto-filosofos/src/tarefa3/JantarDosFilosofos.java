package tarefa3;

import java.util.concurrent.Semaphore;

/**
 * Classe principal da Tarefa 3.
 * 
 * Responsável por:
 * - Criar filósofos e garfos
 * - Controlar o tempo de execução
 * - Encerrar as threads corretamente
 * - Apresentar métricas finais
 */
public class JantarDosFilosofos {

    private static final int TOTAL_FILOSOFOS = 5;
    private static final long TEMPO_EXECUCAO = 2 * 60 * 1000; // 2 minutos

    public static void main(String[] args) throws InterruptedException {

        Garfo[] garfos = new Garfo[TOTAL_FILOSOFOS];
        Filosofo[] filosofos = new Filosofo[TOTAL_FILOSOFOS];

        // Semáforo global: no máximo N-1 filósofos tentando comer
        Semaphore semaforoGlobal = new Semaphore(TOTAL_FILOSOFOS - 1);

        // Criação dos garfos
        for (int i = 0; i < TOTAL_FILOSOFOS; i++) {
            garfos[i] = new Garfo(i);
        }

        // Criação dos filósofos
        for (int i = 0; i < TOTAL_FILOSOFOS; i++) {
            Garfo esquerdo = garfos[i];
            Garfo direito = garfos[(i + 1) % TOTAL_FILOSOFOS];

            filosofos[i] = new Filosofo(i, esquerdo, direito, semaforoGlobal);
            filosofos[i].start();
        }

        // Tempo mínimo exigido pelo enunciado
        Thread.sleep(TEMPO_EXECUCAO);

        // Encerramento controlado
        for (Filosofo f : filosofos) {
            f.parar();
        }

        // Aguarda todas as threads finalizarem
        for (Filosofo f : filosofos) {
            f.join();
        }

        // ===== MÉTRICAS =====
        System.out.println("\n===== MÉTRICAS FINAIS - TAREFA 3 =====");

        double[] refeicoes = new double[TOTAL_FILOSOFOS];
        double soma = 0;

        for (int i = 0; i < TOTAL_FILOSOFOS; i++) {
            Filosofo f = filosofos[i];
            refeicoes[i] = f.getVezesQueComeu();
            soma += refeicoes[i];

            System.out.printf(
                "Filósofo %d | Refeições: %d | Tempo médio de espera: %.2f ms%n",
                f.getFilosofoId(),
                f.getVezesQueComeu(),
                f.getTempoMedioEspera()
            );
        }

        // Cálculo do coeficiente de variação (fairness)
        double media = soma / TOTAL_FILOSOFOS;
        double variancia = 0;

        for (double r : refeicoes) {
            variancia += Math.pow(r - media, 2);
        }

        variancia /= TOTAL_FILOSOFOS;
        double desvioPadrao = Math.sqrt(variancia);
        double coeficienteVariacao = desvioPadrao / media;

        System.out.printf(
            "Coeficiente de variação (fairness): %.3f%n",
            coeficienteVariacao
        );
    }
}
