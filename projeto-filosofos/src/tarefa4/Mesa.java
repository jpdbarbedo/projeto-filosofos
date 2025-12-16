package tarefa4;

import java.util.LinkedList;
import java.util.Queue;

/**
 * A Mesa atua como um MONITOR.
 * 
 * Ela controla o acesso aos garfos de forma centralizada,
 * garantindo:
 * - Ausência de deadlock
 * - Ausência de starvation
 * - Fairness entre os filósofos
 * 
 * Para garantir justiça, é utilizada uma FILA de espera.
 */
public class Mesa {

    private static final int PENSANDO = 0;
    private static final int FAMINTO = 1;
    private static final int COMENDO = 2;

    private final int totalFilosofos;
    private final int[] estado;

    // Fila para garantir fairness
    private final Queue<Integer> fila;

    public Mesa(int totalFilosofos) {
        this.totalFilosofos = totalFilosofos;
        this.estado = new int[totalFilosofos];
        this.fila = new LinkedList<>();

        for (int i = 0; i < totalFilosofos; i++) {
            estado[i] = PENSANDO;
        }
    }

    /**
     * Método chamado quando um filósofo deseja comer.
     * 
     * Ele entra na fila e só pode comer quando:
     * - Estiver no início da fila
     * - Seus vizinhos não estiverem comendo
     */
    public synchronized void pegarGarfos(int id) throws InterruptedException {

        estado[id] = FAMINTO;
        fila.add(id);

        System.out.println("[Filósofo " + id + "] está faminto e entrou na fila");

        while (!podeComer(id)) {
            wait();
        }

        fila.poll();
        estado[id] = COMENDO;

        System.out.println("[Filósofo " + id + "] recebeu permissão para comer");
    }

    /**
     * Libera os garfos e acorda os filósofos em espera.
     */
    public synchronized void soltarGarfos(int id) {

        estado[id] = PENSANDO;
        System.out.println("[Filósofo " + id + "] soltou os garfos");

        notifyAll();
    }

    /**
     * Um filósofo pode comer se:
     * - Ele está faminto
     * - Está no início da fila
     * - Seus vizinhos não estão comendo
     */
    private boolean podeComer(int id) {

        int esquerda = (id + totalFilosofos - 1) % totalFilosofos;
        int direita = (id + 1) % totalFilosofos;

        return estado[id] == FAMINTO
                && fila.peek() == id
                && estado[esquerda] != COMENDO
                && estado[direita] != COMENDO;
    }
}
