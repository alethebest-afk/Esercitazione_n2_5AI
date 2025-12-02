import java.util.List;

public class InizioGara {
    public static void main(String[] args) throws Exception {
        System.out.println("Gara atletica ");

        Giudice g = new Giudice();
        GestioneFile gf = new GestioneFile(true);  // true per visualizzare il file dopo il salvataggio

        List<String> nomiAtleti = gf.caricaPartecipanti("partecipanti.txt");

        if (nomiAtleti.isEmpty()) {
            System.out.println("Nessun partecipante trovato nel file partecipanti.txt");
            return;
        }

        Thread[] threads = new Thread[nomiAtleti.size()];
        int i = 0;
        for (String nome : nomiAtleti) {
            Atleta a = g.registraAtleta(nome);
            threads[i] = new Thread(a);
            i++;
        }

        g.annunciaGara();

        for (Thread t : threads) {
            t.start();
        }

        // Attendi che tutti i thread finiscano
        for (Thread t : threads) {
            t.join();
        }

        g.vincitorePodio();

        gf.salvaClassifica(g.getClassificaTesto());

        System.out.println("Gara conclusa.");
    }
}