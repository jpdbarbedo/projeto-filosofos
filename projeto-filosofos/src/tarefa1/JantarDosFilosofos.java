package tarefa1;

/**
 * Classe principal da Tarefa 1.
 *
 * Esta classe é responsável apenas por:
 * - Criar os garfos
 * - Criar os filósofos
 * - Iniciar as threads
 *
 * Não há lógica de controle ou prevenção de deadlock aqui,
 * pois o objetivo desta tarefa é justamente observar
 * o problema ocorrendo.
 */
public class JantarDosFilosofos {

    public static void main(String[] args) {

        final int NUM_FILOSOFOS = 5;

        Garfo[] garfos = new Garfo[NUM_FILOSOFOS];
        Filosofo[] filosofos = new Filosofo[NUM_FILOSOFOS];

        // Criação dos garfos (um para cada posição na mesa)
        for (int i = 0; i < NUM_FILOSOFOS; i++) {
            garfos[i] = new Garfo(i);
        }

        /*
         * Criação dos filósofos.
         *
         * Cada filósofo recebe:
         * - O garfo da sua esquerda
         * - O garfo da sua direita
         *
         * A expressão (i + 1) % NUM_FILOSOFOS
         * garante que o último filósofo pegue
         * o primeiro garfo, formando a mesa circular.
         */
        for (int i = 0; i < NUM_FILOSOFOS; i++) {
            filosofos[i] = new Filosofo(
                i,
                garfos[i],
                garfos[(i + 1) % NUM_FILOSOFOS]
            );
            filosofos[i].start();
        }

        System.out.println(
            "Simulação iniciada. A ocorrência de deadlock é possível e esperada nesta tarefa."
        );
    }
}
