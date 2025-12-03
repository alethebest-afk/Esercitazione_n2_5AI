import java.util.List;

/**
 * Classe principale dell'applicazione che avvia la gara atletica.
 */
public class InizioGara {
    /**
     * Metodo principale che avvia l'applicazione.
     * 
     * @param args Argomenti da riga di comando (non utilizzati)
     * @throws Exception Se si verifica un errore durante l'esecuzione
     */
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

        for (Thread t : threads) {
            t.join();
        }

        g.vincitorePodio();

        gf.salvaClassifica(g.getPodioTesto());

        System.out.println("Gara conclusa.");
    }
}