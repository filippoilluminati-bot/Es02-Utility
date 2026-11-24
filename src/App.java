import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Classe principale dell'applicazione.
 * Punto di partenza standard.
 *
 * @author Nome Cognome
 * @version 1.0
 */
public class App {

    /**
     * Metodo principale (entry point) avviato dalla Java Virtual Machine.
     *
     * @param args Eventuali argomenti passati da riga di comando.
     * @throws IOException In caso di errore durante la lettura dallo stream di input.
     */
    public static void main(String[] args) throws IOException {
        String titoloProgetto = "Esercitazione Java 25 - 4ª ITT";
        stampaIntestazione(titoloProgetto);
        // TODO: Inserisci qui il codice dell'esercizio
        int valore=0;
        float val=0;
        double v=0.0;
        String stringa="";
        String[] vociMenu = {"Inserisci intero", "Inserisci float", "Inserisci double", "Inserisci String"};
        int scelta;
        do {
            scelta=Utility.mostraMenu("Inserimento valori", vociMenu);
            switch (scelta) {
                case 1: 
                    valore=Utility.leggiIntero("inserisci un numero intero: "); 
                    System.out.println("il valore inserito è: "+valore);
                break;
                case 2: 
                    val=Utility.leggiFloat("inserisci un numero float: "); 
                    System.out.println("il valore inserito è: "+val);
                break;
                case 3: 
                    v=Utility.leggiDouble("inserisci un numero double: "); 
                    System.out.println("il valore inserito è: "+v);
                break;
                case 4:
                    stringa=Utility.lettiString("inserisci una stringa: ");
                    System.out.println("la stringa inserita è: "+stringa);
                break;
                case 0: System.out.println("Chiusura programma..."); break;
            }
        } while (scelta != 0);
    }

    /**
     * Metodo di utilità che stampa a video un titolo incorniciato.
     *
     * @param titolo Il testo da visualizzare come intestazione.
     */
    public static void stampaIntestazione(String titolo) {
        System.out.println("=========================================");
        System.out.println("===   " + titolo );
        System.out.println("=========================================");
    }
}

