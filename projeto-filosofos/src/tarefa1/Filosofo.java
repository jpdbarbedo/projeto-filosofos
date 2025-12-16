package tarefa1;

import java.util.Random;

/**
 * Classe Filosofo
 * ----------------
 *
 * Cada filósofo é representado por uma thread independente.
 * Isso significa que todos os filósofos executam concorrentemente,
 * simulando a ideia de processos que competem por recursos compartilhados.
 *
 * Nesta Tarefa 1, o objetivo NÃO é resolver o problema,
 * mas sim reproduzir a situação clássica onde um deadlock pode ocorrer.
 *
 * Por isso, todos os filósofos seguem exatamente a mesma estratégia
 * ao tentar comer.
 */
public class Filosofo extends Thread {

    // Identificador lógico do filósofo (usado apenas para logs)
    private final int id;

    // Garfo à esquerda do filósofo
    private final Garfo garfoEsquerdo;

    // Garfo à direita do filósofo
    private final Garfo garfoDireito;

    // Gerador de números aleatórios para simular tempos reais
    private final Random random = new Random();

    /**
     * Construtor do filósofo.
     *
     * Recebe os dois garfos que ficam ao seu lado.
     * A associação entre filósofos e garfos é feita
     * na classe principal.
     */
    public Filosofo(int id, Garfo esquerdo, Garfo direito) {
        this.id = id;
        this.garfoEsquerdo = esquerdo;
        this.garfoDireito = direito;
    }

    /**
     * Método executado quando a thread é iniciada.
     *
     * O loop é propositalmente infinito, pois nesta tarefa
     * não existe controle de tempo de execução.
     *
     * A ideia é permitir observar o comportamento do sistema
     * ao longo do tempo e verificar se o deadlock ocorre.
     */
    @Override
    public void run() {
        try {
            while (true) {
                pensar();
                comer();
            }
        } catch (InterruptedException e) {
            // Boa prática: restaurar o estado de interrupção da thread
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Simula o período em que o filósofo está pensando.
     *
     * Durante esse tempo, o filósofo NÃO acessa nenhum
     * recurso compartilhado, portanto não há necessidade
     * de sincronização.
     *
     * O tempo de pensamento é aleatório entre 1 e 3 segundos,
     * conforme especificado no enunciado do trabalho.
     */
    private void pensar() throws InterruptedException {
        log("começou a pensar");
        Thread.sleep(1000 + random.nextInt(2000));
    }

    /**
     * Método que representa a tentativa de alimentação do filósofo.
     *
     * Este é o ponto central da Tarefa 1.
     *
     * Todos os filósofos:
     * 1. Tentam pegar primeiro o garfo da esquerda
     * 2. Depois tentam pegar o garfo da direita
     *
     * Quando todos fazem isso ao mesmo tempo,
     * pode acontecer de cada filósofo ficar segurando
     * apenas um garfo e esperando indefinidamente pelo outro,
     * caracterizando um deadlock.
     */
    private void comer() throws InterruptedException {

        log("tentando pegar o garfo esquerdo (" + garfoEsquerdo.getId() + ")");

        synchronized (garfoEsquerdo) {

            log("pegou o garfo esquerdo (" + garfoEsquerdo.getId() + ")");

            /*
             * Esta pequena pausa não é obrigatória,
             * mas ajuda a aumentar a chance de todos
             * os filósofos pegarem o garfo esquerdo
             * antes de tentar o direito, facilitando
             * a ocorrência do deadlock.
             */
            Thread.sleep(100);

            log("tentando pegar o garfo direito (" + garfoDireito.getId() + ")");

            synchronized (garfoDireito) {

                log("pegou os dois garfos e começou a comer");

                // Simula o tempo de alimentação (entre 1 e 3 segundos)
                Thread.sleep(1000 + random.nextInt(2000));

                log("terminou de comer e soltou os garfos");
            }
        }
    }

    /**
     * Método auxiliar para padronizar as mensagens de log.
     *
     * Facilita a leitura da saída e ajuda a entender
     * o comportamento concorrente do sistema.
     */
    private void log(String msg) {
        System.out.println("[Filósofo " + id + "] " + msg);
    }
}
