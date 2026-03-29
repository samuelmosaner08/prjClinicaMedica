import java.util.Random;

public class Paziente {
    private String nomeCompleto;
    private int ID;

    public Paziente(String nome){
        Random rand = new Random();
        this.nomeCompleto = nome;
        this.ID = rand.nextInt(1000);
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public int getID() {
        return ID;
    }

    @Override
    public String toString() {
        return "Paziente{" +
                "nomeCompleto='" + nomeCompleto + '\'' +
                ", ID=" + ID +
                '}';
    }
}
