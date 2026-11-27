import java.io.*;

public class TestAllenamento{
    public static void main(String[]args){
        BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
        String nome="";
        String cognome="";
        String disciplina="";
        int dim=0;
        int indice=0;
        double tempo=0.0;
        double medio=0.0;
        double veloce=0.0;
        int scelta=7; //inizializzo scelta a 7 per evitare errori
        boolean valido=false;

        nome = Utility.leggiString("Inserisci il nome: ");
        System.out.println("il nome inserito è: "+nome);
        cognome = Utility.leggiString("Inserisci il cognome: "),
        System.out.println("il cognome inserito è: "+cognome);
        Utility.leggiIntero("Inserisci il numero di giri: ");
        System.out.println("il numero di giri inserito è: "+dim);
        disciplina = Utility.leggiString("Inserisci la disciplina: ");
        System.out.println("la disciplina inserita è: "+disciplina);
    
        SchedaAllenamento mioAllenamento;                                          //allocazione oggetto
        mioAllenamento=new SchedaAllenamento(nome, disciplina, dim, cognome);
        do{                 //inizio ciclo do while per far rivedere ogni volta il menù esce quando l'utente scrive 0
            scelta=7;
            //ogni volta che eseguo un punto del menù prima di far stampare riemposto ad un valore che sono sicuro non mi dia problemi per 
            //evitare errore che resti memorizato un valore vecchio di scelta
            System.out.println("===========================================");
            System.out.println("MENU GESTIONE");
            System.out.println("===========================================");
            System.out.println("1. Registra nuovo tempo giro");
            System.out.println("2. Visualizza dettaglio scheda");
            System.out.println("3. Visualizza statistiche (Totale, Media, Giro Veloce)");
            System.out.println("4. Modifica un tempo gia' inserito");
            System.out.println("0. Esci");
            System.out.println("===========================================");
            valido=false;
            while(valido==false){
                try{

                    System.out.println("inserisci la tua scelta: ");
                    scelta=Integer.parseInt(console.readLine());
                    if((scelta<0) || scelta >4){                            //controllo che scelta sia un valore compreso tra le scelta del menù
                        System.out.println("numero inserito non valido");
                        valido=false;
                    }else{
                        valido=true;                                //esce da ciclo while solo quando supera tutti e 3 i controlli altrimenti richiedo la scelta
                    }
                    
                }catch(NumberFormatException e){                                        //controllo che la variabile scelta sia un numero
                    System.out.println("il valore inserito non e' un numero");
                    valido=false;
                }catch(IOException e2){                                                 //controllo generale sugli input/output
                    System.out.println("si e' verificato un errore di input/output");
                    valido=false;
                }
            }
            
            switch(scelta){                         //inizio switch case per le scelta del menu
                case 1:
                    valido=false;               //inizializzo valido a false per eseguire i controlli 
                    while(valido==false){
                        try{
                            System.out.println("inserisci il nuovo tempo del giro: ");
                            tempo=Double.parseDouble(console.readLine());
                            valido=true;            //imposto a true solo quando supera i controlli
                        //tutti i catch intervengo quando avviene la lettura quindi se arriva qui ha superato i controlli posso mettere valido a true
                        }catch(NumberFormatException e){                                    //controlla sia un numero
                            System.out.println("il valore inserito non e' un numero");
                            valido=false;
                        }catch(IOException e2){                                             //controllo generale per input/output
                            System.out.println("si e' verificato un errore di input/output");
                            valido=false;
                        }
                    }

                    if(mioAllenamento.registraGiro(tempo)==true){                   //controllo semplicemente se la registrazione del giro è andata bene
                        System.out.println("giro registrato correttamente");        //mioAllenamento.registraGiro(tempo) restituisce bool
                    }else{
                        System.out.println("qualcosa e' andato storto nell'inserimento del giro");
                    }

                break;
                case 2:
                    mioAllenamento.stampaDettagioScheda();
                    break; 

                case 3:
                    mioAllenamento.tempoTotale();
                    medio=mioAllenamento.tempoMedio();
                    System.out.println("la media dei tempi inseti e' di "+medio);
                    veloce=mioAllenamento.tempoMigliore();
                    System.out.println("il tempo registrato più veloce e' di: "+veloce);
                    break;

                case 4:

                    valido=false;
                    while(valido==false){
                        try{
                            System.out.println("inserisci l'indice del giro che vuoi modificare: ");
                            indice=Integer.parseInt(console.readLine());
                            valido=true;
                        }catch(NumberFormatException e){
                            System.out.println("il valore inserito non e' un numero");
                            valido=false;
                        }catch(IOException e2){
                            System.out.println("si e' verificato un errore di input/output");
                            valido=false;
                        }
                    }
//controlli uguali agli altre due eseguiti sopra ogni volta perima di iniziare il controllo di una nuova
//variabile inizializzo valido a false perche esce dal controllo prima che è true e non funzionerebbe il controllo successivo
                    valido=false;
                    while(valido==false){
                        try{
                            System.out.println("inserisci il nuovo tempo del giro: ");
                            tempo=Double.parseDouble(console.readLine());
                            valido=true;
                        }catch(NumberFormatException e){
                            System.out.println("il valore inserito non e' un numero");
                            valido=false;
                        }catch(IOException e2){
                            System.out.println("si e' verificato un errore di input/output");
                            valido=false;
                        }
                    }

                    mioAllenamento.modificaTempoIndice(indice, tempo);
                    break;

                case 0:
                    System.out.println("Grazie per aver usato il nostro programma");
                    break;
            }           //fine switch case
        }while(scelta!=0);          //fine ciclo do while
    }   //fine main
}