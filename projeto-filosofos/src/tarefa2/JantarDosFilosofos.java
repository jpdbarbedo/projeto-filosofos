package tarefa2;

/**
 * Classe principal da Tarefa 2.
 *
 * Esta classe é responsável por:
 * - Criar os filósofos e garfos
 * - Iniciar o experimento
 * - Controlar o tempo de execução
 * - Coletar e exibir as métricas finais
 */
public class JantarDosFilosofos {

    private static final int TOTAL_FILOSOFOS = 5;
    private static final long TEMPO_EXECUCAO = 5 * 60 * 1000; // 5 minutos

    public static void main(String[] args) throws InterruptedException {

        long inicioExecucao = System.currentTimeMillis();

        Garfo[] garfos = new Garfo[TOTAL_FILOSOFOS];
        Filosofo[] filosofos = new Filosofo[TOTAL_FILOSOFOS];

        // Criação dos garfos
        for (int i = 0; i < TOTAL_FILOSOFOS; i++) {
            garfos[i] = new Garfo(i);
        }

        // Criação e inicialização dos filósofos
        for (int i = 0; i < TOTAL_FILOSOFOS; i++) {

            Garfo esquerdo = garfos[i];
            Garfo direito = garfos[(i + 1) % TOTAL_FILOSOFOS];

            filosofos[i] = new Filosofo(
                    i,
                    esquerdo,
                    direito,
                    TOTAL_FILOSOFOS,
                    inicioExecucao,
                    TEMPO_EXECUCAO
            );
            filosofos[i].start();
        }

        // Aguarda o término do tempo do experimento
        Thread.sleep(TEMPO_EXECUCAO);

        /* ===================== RELATÓRIO FINAL ===================== */

        System.out.println("\n===== MÉTRICAS FINAIS - TAREFA 2 =====");

        double soma = 0;

        for (Filosofo f : filosofos) {
            soma += f.getVezesQueComeu();
            System.out.printf(
                    "Filósofo %d | Refeições: %d | Tempo médio de espera: %.2f ms%n",
                    f.getFilosofoId(),
                    f.getVezesQueComeu(),
                    f.getTempoMedioEspera()
            );
        }

        // Cálculo do coeficiente de variação (fairness)
        double media = soma / TOTAL_FILOSOFOS;
        double somaQuadrados = 0;

        for (Filosofo f : filosofos) {
            somaQuadrados += Math.pow(f.getVezesQueComeu() - media, 2);
        }

        double desvioPadrao = Math.sqrt(somaQuadrados / TOTAL_FILOSOFOS);
        double coeficienteVariacao = desvioPadrao / media;

        System.out.printf("Coeficiente de variação (fairness): %.3f%n", coeficienteVariacao);

        System.exit(0);
    }
}
