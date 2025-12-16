package tarefa2;

/**
 * Classe Garfo
 * ------------
 *
 * Representa um garfo do jantar.
 *
 * Nesta tarefa, o garfo é utilizado como monitor,
 * ou seja, como um objeto de sincronização.
 *
 * Apenas um filósofo pode segurar um garfo por vez,
 * o que é garantido pelo uso do synchronized.
 */
public class Garfo {

    // Identificador do garfo (apenas para depuração e métricas)
    private final int id;

    // Tempo total que o garfo permaneceu em uso
    private long tempoEmUso = 0;

    // Momento em que o garfo foi adquirido
    private long inicioUso = 0;

    public Garfo(int id) {
        this.id = id;
    }

    /**
     * Marca o início da utilização do garfo.
     */
    public synchronized void iniciarUso() {
        inicioUso = System.currentTimeMillis();
    }

    /**
     * Marca o fim da utilização do garfo e acumula o tempo de uso.
     */
    public synchronized void finalizarUso() {
        tempoEmUso += (System.currentTimeMillis() - inicioUso);
    }

    public long getTempoEmUso() {
        return tempoEmUso;
    }

    public int getId() {
        return id;
    }
}
