import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe per la gestione dei file dell'applicazione.
 * Fornisce metodi per caricare i partecipanti da file e salvare la classifica.
 */
public class GestioneFile {

    /** Nome del file in cui salvare la classifica */
    private String fileName = "classifica.txt";
    private boolean visualizzaDopoScrittura;

    /**
     * Costruttore di default. La visualizzazione del file dopo il salvataggio è disattivata.
     */
    public GestioneFile() {
        this.visualizzaDopoScrittura = false;
    }

    /**
     * Costruttore con parametri.
     * 
     * @param visualizzaDopoScrittura true per visualizzare il contenuto del file dopo il salvataggio
     */
    public GestioneFile(boolean visualizzaDopoScrittura) {
        this.visualizzaDopoScrittura = visualizzaDopoScrittura;
    }

    /**
     * Salva la classifica nel file di testo.
     * 
     * @param classifica Testo contenente la classifica da salvare
     */
    public void salvaClassifica(String classifica) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(classifica);
            System.out.println("Classifica salvata in " + fileName);
        } catch (IOException e) {
            System.out.println("Errore durante la scrittura del file: " + e.getMessage());
            return;
        }

        if (visualizzaDopoScrittura) {
            System.out.println("Contenuto del file:");
            visualizzaFile();
        }
    }

    private void visualizzaFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Errore durante la lettura del file: " + e.getMessage());
        }
    }

    /**
     * Carica i nomi dei partecipanti da un file di testo.
     * Ignora le righe vuote e i commenti (righe che iniziano con #).
     * 
     * @param percorsoFile Percorso del file contenente i nomi dei partecipanti
     * @return Lista di stringhe contenenti i nomi degli atleti
     */
    public List<String> caricaPartecipanti(String percorsoFile) {
        List<String> nomi = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(percorsoFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty() && !line.startsWith("#")) {
                    nomi.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Errore durante la lettura del file dei partecipanti: " + e.getMessage());
        }
        return nomi;
    }
}