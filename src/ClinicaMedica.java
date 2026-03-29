import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Stack;

public class ClinicaMedica {
    private String nomeClinica;
    private int maxRichieste;
    private int numPazienti;
    private Paziente[] elencoPazienti;
    private Deque<Richiesta> elencoRichieste;
    private Stack<Richiesta> richiesteProcessate;
    private Stack<String> elencoOperazioni;

    public ClinicaMedica(String nomeClinica, int maxRichieste) {
        this.nomeClinica = nomeClinica;
        this.maxRichieste = maxRichieste;
        this.numPazienti = 0;
        this.elencoPazienti = new Paziente[maxRichieste];
        this.elencoRichieste = new ArrayDeque<>();
        this.richiesteProcessate = new Stack<>();
        this.elencoOperazioni = new Stack<>();
    }

    public void registraPaziente(Paziente p) {
        if (numPazienti < maxRichieste) {
            elencoPazienti[numPazienti] = p;
            numPazienti++;
            elencoOperazioni.push("inserito nuovo paziente");
        } else {
            Paziente[] temp = new Paziente[maxRichieste * 2];
            for (int i = 0; i < maxRichieste; i++) {
                temp[i] = elencoPazienti[i];
            }
            elencoPazienti = temp;
            maxRichieste *= 2;

            elencoPazienti[numPazienti] = p;
            numPazienti++;

            elencoOperazioni.push("inserito nuovo paziente");
        }
    }

    public void inserisciRichiesta(Richiesta r){
        if (r.getPriorità().equals("Urgente")){
            elencoRichieste.addFirst(r);
            elencoOperazioni.push("inserito richiesta urgente");
        } else {
            elencoRichieste.addLast(r);
            elencoOperazioni.push("inserito richiesta normale");
        }
    }

    public void processaRichiesta(){
        richiesteProcessate.push(elencoRichieste.peekFirst());
        elencoRichieste.removeFirst();
        elencoOperazioni.push("processato richiesta");
    }

    public void rimuoviRichiesta(int IDPaziente){
        elencoRichieste.removeIf(r -> r.getPaziente().getID() == IDPaziente);
        elencoOperazioni.push("rimosso richeista");
    }

    public String stampaElencoPazienti(){
        String str = "ELENCO PAZIENTI";

        for (int i = 0; i < numPazienti; i++){
            str += "\n" + elencoPazienti[i].toString();
        }

        elencoOperazioni.push("visualizzato elenco pazienti");
        return str;
    }

    public String stampaElencoRichieste(){
        String str = "ELENCO RICHIESTE";

        for (Richiesta r : elencoRichieste) {
            str += "\n" + r.toString();
        }

        elencoOperazioni.push("visualizzato elenco richieste");
        return str;
    }

    public String stampaRichiesteProcessate(){
        String str = "RICHIESTE PROCESSATE";

        for (Richiesta r : richiesteProcessate){
            str += "\n" + r.toString();
        }

        elencoOperazioni.push("visualizzato elenco richieste processato");
        return str;
    }

    public String stampaElencoOperazioni(){
        String str = "ELENCO OPERAZIONI ";

        for (String operazione :  elencoOperazioni){
            str += "\n" + operazione.toString();
        }

        elencoOperazioni.push("visualizzato elenco operazioni");
        return str;
    }

    public String stampaRichiesteUrgenti(){
        String str  = "RICHIESTE URGENTI";

        for (Richiesta r : elencoRichieste) {
            if (r.getPriorità().equals("Urgente")) {
                str += "\n" + r.toString();
            }
        }
        elencoOperazioni.push("visualizzato richieste urgenti");

        return str;
    }

    public String stampaRichiesteNormali(){
        String str = "RICHIESTE NORMALI";

        for (Richiesta r : elencoRichieste) {
            if (r.getPriorità().equals("Normale")) {
                str += "\n" + r.toString();
            }
        }
        elencoOperazioni.push("visualizzato richieste normali");

        return str;
    }






}
