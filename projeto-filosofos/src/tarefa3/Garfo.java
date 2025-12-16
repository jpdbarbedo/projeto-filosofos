package tarefa3;

import java.util.concurrent.Semaphore;

/**
 * Representa um garfo.
 * 
 * Cada garfo é protegido por um semáforo binário,
 * garantindo que apenas um filósofo possa utilizá-lo
 * por vez.
 */
public class Garfo {

    private final int id;
    private final Semaphore semaforo;

    public Garfo(int id) {
        this.id = id;
        this.semaforo = new Semaphore(1);
    }

    /**
     * Tenta pegar o garfo.
     * Se já estiver em uso, a thread fica bloqueada.
     */
    public void pegar() throws InterruptedException {
        semaforo.acquire();
    }

    /**
     * Libera o garfo para outro filósofo.
     */
    public void soltar() {
        semaforo.release();
    }

    public int getId() {
        return id;
    }
}
