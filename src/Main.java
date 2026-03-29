import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Nome clinica: ");
        String nClinica = input.next();

        System.out.println("Max pazienti: ");
        int maxPazienti = input.nextInt();
        ClinicaMedica clinicaMedica = new ClinicaMedica(nClinica, maxPazienti);

        int scelta;

        do {
            System.out.println("--- MENU CLINICA ---" +
                    "\n[1] Registrare un nuovo paziente" +
                    "\n[2] Inserire una nuova richiesta di visita" +
                    "\n[3] Visualizzare tutte le richieste ancora presenti nel sistema" +
                    "\n[4] Processare una richiesta" +
                    "\n[5] Distinguere le richieste ordinarie da quelle urgenti" +
                    "\n[6] Annullare una richiesta non ancora processata" +
                    "\n[7] Mostrare le operazioni più recenti effettuate nel sistema" +
                    "\n[8] Stampare l’elenco completo dei pazienti" +
                    "\n[9] Stampare Richieste processate" +
                    "\n[10] Uscire");

            scelta = input.nextInt();
            input.nextLine();

            switch (scelta){
                case 1:
                    System.out.println("Nome completo paziente: ");
                    String nome = input.nextLine();

                    Paziente p = new Paziente(nome);

                    clinicaMedica.registraPaziente(p);
                    break;
                case 2:
                    System.out.println("Nome paziente: ");
                    String nome1 = input.nextLine();

                    Paziente p1 = new Paziente(nome1);

                    System.out.println("Specialità medica: ");
                    String specMedica = input.next();

                    String priorità;
                    do {
                        System.out.println("Priorità(Urgente/Normale): ");
                        priorità = input.next();
                    } while (!priorità.equals("Urgente") && !priorità.equals("Normale"));

                    Richiesta r = new Richiesta(p1, specMedica, priorità);

                    clinicaMedica.inserisciRichiesta(r);
                    break;
                case 3:
                    System.out.println(clinicaMedica.stampaElencoRichieste());
                    break;
                case 4:
                    clinicaMedica.processaRichiesta();
                    break;
                case 5:
                    System.out.println(clinicaMedica.stampaRichiesteUrgenti());
                    System.out.println(clinicaMedica.stampaRichiesteNormali());
                    break;
                case 6:
                    System.out.println("ID paziente: ");
                    int ID = input.nextInt();

                    clinicaMedica.rimuoviRichiesta(ID);
                    break;
                case 7:
                    System.out.println(clinicaMedica.stampaElencoOperazioni());
                    break;
                case 8:
                    System.out.println(clinicaMedica.stampaElencoPazienti());
                    break;
                case 9:
                    System.out.println(clinicaMedica.stampaRichiesteProcessate());
                    break;
                case 10:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Inserisci numero valido");
                    break;
            }
        }while (scelta != 10);

    }
}