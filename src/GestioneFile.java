import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GestioneFile {

    private String fileName = "classifica.txt";
    private boolean visualizzaDopoScrittura;

    public GestioneFile() {
        this.visualizzaDopoScrittura = false;
    }

    public GestioneFile(boolean visualizzaDopoScrittura) {
        this.visualizzaDopoScrittura = visualizzaDopoScrittura;
    }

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