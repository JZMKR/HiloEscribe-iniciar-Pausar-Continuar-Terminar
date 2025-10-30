public class HiloEscribe extends Thread {
    private String[] info;
    private int ini;
    private int tmp;
    private Posicion p;

    private final Object pauseLock = new Object();
    private volatile boolean paused = false;
    private volatile boolean terminated = false;

    public HiloEscribe(Posicion x){ this.p = x; }
    public void setTmp(int tmp) { this.tmp = tmp; }
    public void setIni(int x){ ini = x; }
    public void setInfo(String[] x){ info = x; }

    public void pausar() { paused = true; }
    public void continuar() {
        synchronized (pauseLock) {
            paused = false;
            pauseLock.notifyAll();
        }
    }
    public void terminar() {
        terminated = true;
        this.interrupt();           
        synchronized (pauseLock) {  
            pauseLock.notifyAll();
        }
    }
    public boolean isPaused() { return paused; }
    public boolean isTerminated() { return terminated; }

    private void waitIfPaused() throws InterruptedException {
        synchronized (pauseLock) {
            while (paused && !terminated) {
                pauseLock.wait();
            }
        }
    }

    @Override
    public void run() {
        int i = ini;
        while (!terminated) {
            try {
                waitIfPaused();

               
                synchronized (p) {
                    info[p.getP()] = getName() + i + "-" + p.getP();
                    p.incrementa();
                }

              
                int restante = Math.max(0, tmp);
                while (restante > 0 && !terminated) {
                    int tramo = Math.min(restante, 50);
                    Thread.sleep(tramo);
                    restante -= tramo;
                    waitIfPaused();
                }

                i++; 
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("NO HAY ESPACIO");
                break; 
            } catch (InterruptedException e) {
                if (terminated) {
                    System.out.println("INTERRUPCION POR TERMINAR");
                    break;
                }
               
            }
        }
    }
}

