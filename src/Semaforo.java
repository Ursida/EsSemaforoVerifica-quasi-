import javax.swing.plaf.ColorUIResource;

public class Semaforo  implements Runnable { // inzializzazione variabili
    String Colore;
    int tempo;

    public Semaforo(String Colore, int tempo) {
        this.Colore = Colore;
        this.tempo = tempo;
    }

    public void run() {
            try {
                for (int i=0; i <= 3 ; i++) {
                    System.out.println(Colore + " acceso " ("+i+"));
                    Thread.sleep(tempo);
                }
            } catch (InterruptedException e) {
                System.out.println(Colore + " interrotto");
            }

        System.out.println( Colore + " spento");
            }
        }
    }

    public static void main(String[] args) {

        System.out.printf(" Quale colore è acceso? ");
        for (int i = 0; i < 3; i++) {
            Thread rosso = new Thread(new Semaforo(" Rosso" + Thread.sleep(700))).start();
            Thread giallo  = new Thread(new Semaforo(" Giallo" + Thread.sleep(500))).start();
            Thread  verde = new Thread(new Semaforo(" Verde " +Thread.sleep(900) )).start();


            System.out.println("Avvio semaforo...");
            rosso.start();
            giallo.start();
            verde.start();

        }
    }
}