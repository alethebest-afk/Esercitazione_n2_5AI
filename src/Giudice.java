import java.util.ArrayList;
import java.util.List;

/**
 * Classe che gestisce la gara, tiene traccia degli atleti registrati,
 * gestisce gli arrivi e genera le classifiche.
 */
public class Giudice {
    private List<Atleta> atletiRegistrati;
    private List<Atleta> podio;
    /** Lunghezza della gara in metri */
    public int lunghezzaGara = 100;
    private String podioTesto = "";
    private String classificaCompleta = "";

    /**
     * Costruttore della classe Giudice.
     * Inizializza le liste degli atleti registrati e del podio.
     */
    public Giudice() {
        this.atletiRegistrati = new ArrayList<>();
        this.podio = new ArrayList<>();
    }

    /**
     * Registra un nuovo atleta alla gara.
     * 
     * @param nome Nome dell'atleta da registrare
     * @return L'oggetto Atleta creato
     */
    public Atleta registraAtleta(String nome) {
        Atleta a = new Atleta(nome, this);
        atletiRegistrati.add(a);
        return a;
    }

    /**
     * Annuncia l'inizio della gara con un conto alla rovescia.
     */
    public void annunciaGara() {
        System.out.println("Gara di velocita in preparazione!");
        System.out.println("Iscritti: " + atletiRegistrati.size() + " atleti");

        for (int i = 3; i > 0; i--) {
            System.out.println("Inizio in " + i + "...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println("VIA!");
    }

    /**
     * Segnala l'arrivo di un atleta al traguardo.
     * 
     * @param atleta L'atleta che è arrivato
     */
    public void segnalaArrivo(Atleta atleta) {
        synchronized (podio) {
            podio.add(atleta);
            System.out.println("Giudice: " + atleta.nome + " e arrivato in posizione " + podio.size() + "!");
        }
    }

    /**
     * Determina i vincitori e genera le classifiche.
     * Attende che tutti gli atleti abbiano finito la gara o siano stati squalificati.
     */
    public void vincitorePodio() {
        while (true) {
            synchronized (podio) {
                if (podio.size() >= atletiRegistrati.size()) {
                    break;
                }
            }

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        generaClassifiche();
    }

    private void generaClassifiche() {
        StringBuilder sbPodio = new StringBuilder();
        StringBuilder sbCompleta = new StringBuilder();
        
        sbPodio.append("PODIO:\n");
        sbCompleta.append("CLASSIFICA COMPLETA:\n");

        synchronized (podio) {
            if (podio.isEmpty()) {
                sbPodio.append("Nessun atleta ha terminato.\n");
                sbCompleta.append("Nessun atleta ha terminato.\n");
                podioTesto = sbPodio.toString();
                classificaCompleta = sbCompleta.toString();
                System.out.print(sbCompleta);
                return;
            }

            int maxPodio = Math.min(3, podio.size());
            for (int i = 0; i < maxPodio; i++) {
                Atleta a = podio.get(i);
                sbPodio.append((i+1) + "°: ").append(a.nome).append("\n");
            }

            for (int i = 0; i < podio.size(); i++) {
                Atleta a = podio.get(i);
                sbCompleta.append((i+1) + "°: ").append(a.nome).append("\n");
            }

            if (podio.size() < atletiRegistrati.size()) {
                int nonArrivati = atletiRegistrati.size() - podio.size();
                sbCompleta.append("\nAtleti non arrivati: ").append(nonArrivati).append("\n");
            }
        }

        podioTesto = sbPodio.toString();
        classificaCompleta = sbCompleta.toString();
        System.out.print(classificaCompleta);
    }

    /**
     * Restituisce il testo del podio (solo primi 3 classificati) per il salvataggio su file.
     * 
     * @return Stringa contenente i primi tre classificati
     */
    public String getPodioTesto() {
        return podioTesto;
    }
}