import java.util.Random;

public class Atleta implements Runnable {
    String nome;
    double metri = 0;
    Giudice giudice;
    private boolean attivo = true; // Per gestire il doping
    private boolean sottoDoping = false;
    private boolean prossimoPassoAccelerato = false;
    private Random random = new Random();

    public Atleta(String nome, Giudice giudice) {
        this.nome = nome;
        this.giudice = giudice;
    }

    @Override
    public void run() {
        //CONTROLLO DOPING
        if (random.nextInt(100) < 20) { // 20% probabilità
            System.out.println(nome + " ha usato doping!");
            if (random.nextInt(100) < 20) { // 20% probabilità di squalifica
                System.out.println(nome + " è stato squalificato per doping!");
                attivo = false;
                return; // Termina immediatamente
            } else {
                sottoDoping = true;
                System.out.println(nome + " ha usato doping: velocità aumentata!");
            }
        }

        //FALSO INIZIO (5% probabilità)
        if (attivo && random.nextInt(100) < 5) {
            System.out.println(nome + " è stato richiamato per falso inizio!");
            try {
                Thread.sleep(3000); // Blocca per 3 secondi
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println(nome + " è stato interrotto durante il fermo.");
                attivo = false;
                return;
            }
        }

        //EVENTI ANOMALI
        try {
            while (attivo && metri < giudice.lunghezzaGara) {
                // Probabilità di scivolata (15%)
                if (random.nextInt(100) < 15) {
                    System.out.println(nome + " scivola!");
                    Thread.sleep(2000); // Blocca per 2 secondi
                    double perdita = 3 + random.nextDouble() * 4; // Perde 3-7 metri
                    metri = Math.max(0, metri - perdita);
                    System.out.println(nome + " si rialza e riprende la corsa.");
                }

                // Probabilità di determinazione (10%)
                if (random.nextInt(100) < 10) {
                    prossimoPassoAccelerato = true;
                    System.out.println(nome + " è determinato!");
                }

                // Calcolo del passo
                double passo = random.nextDouble(10);
                if (sottoDoping) passo *= 1.5; // Effetto doping permanente
                if (prossimoPassoAccelerato) {
                    passo *= 2;
                    prossimoPassoAccelerato = false;
                }

                metri += passo;
                System.out.println(nome + " ha percorso " + String.format("%.2f", metri) + " metri.");
                Thread.sleep(1250);
            }

            if (attivo) {
                System.out.println(nome + " HA FINITO LA GARA!");
                giudice.segnalaArrivo(this);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(nome + " è stato interrotto durante la corsa.");
        }
    }
}