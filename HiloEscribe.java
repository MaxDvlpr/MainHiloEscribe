public class HiloEscribe extends Thread {
    private String info[];
    private int ini;
    private int tmp;
    private Posicion p;
    
    private boolean pausa = false;

    public HiloEscribe(Posicion x){
        this.p = x;
    }

    public void setTmp(int tmp) {
        this.tmp = tmp;
    }

    public void setIni(int x){
        ini = x;
    }

    public void setInfo(String x[]){
        info = x;
    }

    @Override
    public void run() {
        for(int i = ini; i < ini + 5; i++) {
            try {
                synchronized(this) {
                    while(pausa) {
                        wait();
                    }
                }

                synchronized(p) {
                    info[p.getP()] = getName() + i + "-" + p.getP();
                    p.incrementa();
                }

                sleep(tmp);
            } catch(ArrayIndexOutOfBoundsException e) {
                System.out.println("NO HAY ESPACIO");
                break;
            } catch(InterruptedException e) {
                System.out.println(getName() + "Interrumpido.");
            }
        }
    }

    public void pausar() {
        pausa = true;
        System.out.println(getName() + " en pausa");
    }

    public synchronized void continuar() {
        pausa = false;
        System.out.println(getName() + " continua");
        notify();
    }
}
