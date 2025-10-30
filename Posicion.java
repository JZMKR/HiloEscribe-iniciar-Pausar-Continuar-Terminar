public class Posicion {
    private int p = 0;

    public synchronized int getP() {
        return p;
    }

    public synchronized void incrementa() {
        p++;
    }
}
