public class SchedaAllenamento{
    //attributi
    private String nome;
    private String cognome;
    private String disciplina;
    private int contatore;
    private double vettTemp []; //dichiara il vettore
    //costruttore
    public SchedaAllenamento(String nome, String disciplina, int n, String cognome){
        this.cognome=cognome;
        this.nome=nome;
        this.disciplina=disciplina;
        if(n<0){
            n=1;        //se l'utente inserisce un valore negativo o zero sul numero di giri imposto a prescindere il valore a 1
        }
        vettTemp=new double [n]; //alloca vettore (n=l'utente sceglie la grandezza del vettore)
        contatore=0;
    }
    //getter e setter
    public String getCognome(){
        return this.cognome;
    }
    public void setCognome(String cognome){
        this.cognome=cognome;
    }
    public String getNome(){
        return this.nome;
    }
    public void setNome(String nome){
        this.nome=nome;
    }
    public String getDisciplina(){
        return this.disciplina;
    }
    public void setDisciplina(String disciplina){
        this.disciplina=disciplina;
    }
    public int getContatore(){
        return this.contatore;
    }
    public void setContatore(int contatore){
        if(contatore>0){
            this.contatore=contatore;       //quando voglio reimpostare il contatore controllo che non inserisca un valore negativo 
        }else{
            System.out.println("valore inserito non valido");
        }
    }
    public double[] getVettTemp(){
        return vettTemp;
    }
    //metodo incrementa il vettore
    public boolean registraGiro(double tempoInSecondi){
        if(contatore<vettTemp.length){          //vettTemp.length mi restituisce un valore intero che è la lunghezza del vettore
            vettTemp[contatore]=tempoInSecondi;
            contatore++;        //incremento il contatore perchè ho inserito un nuovo giro
            return true;
        }else{
            System.out.println("ERRORE impossible registrare il tempo");
            return false;
        }
    }
    //calcolo somma dei valori dentro il vettore
    public void tempoTotale(){
        double somma=0;
        for(int i=0;i<contatore;i++){
            somma=vettTemp[i]+somma;
        }
        System.out.println("la somma totale dei tempi di "+nome+" e': "+somma);
    }
    //calcolo la media dei tempi inseriti se non ha tempi stampo 0.0
    public double tempoMedio (){
        double somma=0;
		if(contatore>0){
			for(int i=0;i<contatore;i++){
				somma=somma+vettTemp[i];
			}
			double media=somma/contatore;
			return media;
		}else{
			return 0.0;
		}
	}
    //cerco il tempo minore se non ha tempi restituisco 0.0
    public double tempoMigliore(){
        double migliore=vettTemp[0];
        if(contatore>0){
            for(int i=0;i<contatore;i++){
                if(vettTemp[i]<migliore){
                    migliore=vettTemp[i];
                }
            }
            return migliore;
        }
        else{
            return 0.0;
        }
    }
    //modifico il valore ad una posizione specifica del vettore
    public void modificaTempoIndice(int indice, double nuovoTempo){
        if((indice>=0)&&indice<=contatore){
            vettTemp[indice]=nuovoTempo;
            System.out.println("cambio effettuato");
        }
        else{
            System.out.println("ERRORE impossibile cambiare il valore del giro");
        }
    }
    //visualizza dettagio del corridore
    public void stampaDettagioScheda(){
        System.out.println("Atleta: "+nome+" "+cognome+"| Disciplina: "+disciplina+"|Giri registrati: "+contatore+"/"+vettTemp.length);
    }
}