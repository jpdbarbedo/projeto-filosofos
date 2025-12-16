package tarefa1;

/**
 * Classe Garfo
 * ------------
 *
 * O garfo representa um recurso compartilhado no sistema.
 *
 * Ele não possui comportamento próprio, pois sua única
 * função é servir como objeto de sincronização.
 *
 * O uso do bloco synchronized sobre o objeto Garfo
 * garante que apenas um filósofo possa utilizá-lo
 * por vez, caracterizando exclusão mútua.
 */
public class Garfo {

    // Identificador do garfo (utilizado apenas para logs)
    private final int id;

    public Garfo(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
