package tarefa4;

/**
 * Classe principal da Tarefa 4.
 * 
 * Executa o sistema por um tempo mínimo,
 * encerra as threads corretamente
 * e apresenta métricas completas.
 */
public class JantarDosFilosofos {

    private static final int TOTAL_FILOSOFOS = 5;
    private static final long TEMPO_EXECUCAO = 2 * 60 * 1000; // 2 minutos

    public static void main(String[] args) throws InterruptedException {

        Mesa mesa = new Mesa(TOTAL_FILOSOFOS);
        Filosofo[] filosofos = new Filosofo[TOTAL_FILOSOFOS];

        for (int i = 0; i < TOTAL_FILOSOFOS; i++) {
            filosofos[i] = new Filosofo(i, mesa);
            filosofos[i].start();
        }

        Thread.sleep(TEMPO_EXECUCAO);

        // Encerramento controlado
        for (Filosofo f : filosofos) {
            f.parar();
        }

        for (Filosofo f : filosofos) {
            f.join();
        }

        // ===== MÉTRICAS =====
        System.out.println("\n===== MÉTRICAS FINAIS - TAREFA 4 =====");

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

        // Fairness
        double media = soma / TOTAL_FILOSOFOS;
        double variancia = 0;

        for (double r : refeicoes) {
            variancia += Math.pow(r - media, 2);
        }

        variancia /= TOTAL_FILOSOFOS;
        double coeficienteVariacao = Math.sqrt(variancia) / media;

        System.out.printf(
            "Coeficiente de variação (fairness): %.3f%n",
            coeficienteVariacao
        );
    }
}
