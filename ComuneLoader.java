import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ComuneLoader {

    public static Map<String, String> caricaComuni(String nomeFile) {
        Map<String, String> comuni = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(nomeFile))) {
            String line;
            boolean primaLinea = true;

            while ((line = br.readLine()) != null) {
                if (primaLinea) { // salta intestazione
                    primaLinea = false;
                    continue;
                }

                String[] parti = line.split(";");

                String codice = parti[0].trim().toUpperCase();
                String comune = parti[1].trim().toUpperCase();

                comuni.put(comune, codice);
            }

        } catch (IOException e) {
            System.out.println("Errore lettura file comuni");
            e.printStackTrace();
        }

        return comuni;
    }
}