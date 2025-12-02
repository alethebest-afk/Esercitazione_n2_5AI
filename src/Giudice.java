import java.util.ArrayList;
import java.util.List;

public class Giudice {
    private List<Atleta> atletiRegistrati;
    private List<Atleta> podio;
    public int lunghezzaGara = 100;
    private String classificaTesto = "";

    public Giudice() {
        this.atletiRegistrati = new ArrayList<>();
        this.podio = new ArrayList<>();
    }

    public Atleta registraAtleta(String nome) {
        Atleta a = new Atleta(nome, this);
        atletiRegistrati.add(a);
        return a;
    }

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

    public void segnalaArrivo(Atleta atleta) {
        synchronized (podio) {
            podio.add(atleta);
            System.out.println("Giudice: " + atleta.nome + " e arrivato in posizione " + podio.size() + "!");
        }
    }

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

        StringBuilder sb = new StringBuilder();
        sb.append("PODIO:\n");

        synchronized (podio) {
            if (podio.isEmpty()) {
                sb.append("Nessun atleta ha terminato.\n");
                classificaTesto = sb.toString();
                System.out.print(sb);
                return;
            }

            int maxPodio = Math.min(3, podio.size());

            for (int i = 0; i < maxPodio; i++) {
                Atleta a = podio.get(i);
                String posizione;
                switch (i) {
                    case 0:
                        posizione = "PRIMO";
                        break;
                    case 1:
                        posizione = "SECONDO";
                        break;
                    case 2:
                        posizione = "TERZO";
                        break;
                    default:
                        posizione = (i + 1) + "°";
                }
                sb.append(posizione).append(": ").append(a.nome).append("\n");
            }

            if (podio.size() < atletiRegistrati.size()) {
                int nonArrivati = atletiRegistrati.size() - podio.size();
                sb.append("(").append(nonArrivati).append(" atleti non hanno concluso)\n");
            }
        }

        classificaTesto = sb.toString();
        System.out.print(sb);
    }

    public String getClassificaTesto() {
        return classificaTesto;
    }
}