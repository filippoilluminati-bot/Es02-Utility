import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
public class Utility{
    //attributi
    public static BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
    //costruttore
    public Utility(){

    }
    //funzione per leggere un intero
    public static int leggiIntero(String messaggio) {
        int numero=0;
        boolean valido=false;
        do{
            System.out.print(messaggio);
            try{
                numero=Integer.parseInt(console.readLine().trim());
                valido=true;
            }catch(NumberFormatException e) {
                System.out.println("Errore: inserisci un intero.");
            }catch(IOException e1) {
                System.out.println("Errore: " + e1.getMessage());
            }
        } while (!valido);
        return numero;
    }
    //funzione per leggere String
    public static String lettiString(String messaggio){
        String s=new String();
        boolean valido=false;
        do{
            System.out.println(messaggio);
            try{
                s=console.readLine();
                valido=true;
            }catch(IOException e){
                System.out.println("Errore: " + e.getMessage());
            }
        }while(valido==false);
        return s;
    }
    //funzione per leggere float
    public static float leggiFloat(String messaggio){
        float numero=0;
        boolean valido=false;
        do{
            System.out.print(messaggio);
            try{
                numero=Float.parseFloat(console.readLine().trim());
                valido=true;
            }catch(NumberFormatException e) {
                System.out.println("Errore: formato del numero non valido.");
            }catch(IOException e1) {
                System.out.println("Errore: " + e1.getMessage());
            }
        } while (!valido);
        return numero;
    }
    //funzione per leggere double
    public static double leggiDouble(String messaggio){
        double numero=0;
        boolean valido=false;
        do{
            System.out.print(messaggio);
            try{
                numero=Double.parseDouble(console.readLine().trim());
                valido=true;
            }catch(NumberFormatException e) {
                System.out.println("Errore: formato del numero non valido.");
            }catch(IOException e1) {
                System.out.println("Errore: " + e1.getMessage());
            }
        } while (!valido);
        return numero;
    }
    //funzione per stampa menu
    public static int mostraMenu(String titolo, String[] opzioni) {
        System.out.println("\n===========================================");
        System.out.println(" " + titolo.toUpperCase());
        System.out.println("===========================================");
        for (int i = 0; i < opzioni.length; i++) {
            System.out.println((i + 1) + ". " + opzioni[i]);
        }
        System.out.println("0. Exit");
        System.out.println("===========================================");
        return leggiIntero("Scegli un'opzione: ");
    }
}



