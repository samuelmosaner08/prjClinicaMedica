public class Richiesta {
    private Paziente paziente;
    private String specialitàMedica;
    private boolean priorità;

    public Richiesta(Paziente paziente, String specialitàMedica, String prioprità){
        this.paziente = paziente;
        this.specialitàMedica = specialitàMedica;
        if (prioprità.equals("Urgente")){
            this.priorità = true;
        } else {
            this.priorità = false;
        }
    }

    public Paziente getPaziente() {
        return paziente;
    }

    public String getSpecialitàMedica() {
        return specialitàMedica;
    }

    public String getPriorità(){
        if (priorità){
            return "Urgente";
        } else {
            return "Normale";
        }
    }

    @Override
    public String toString() {
        return "Richiesta{" +
                 paziente.toString() +
                ", specialitàMedica='" + specialitàMedica + '\'' +
                ", priorità=" + getPriorità() +
                '}';
    }
}
