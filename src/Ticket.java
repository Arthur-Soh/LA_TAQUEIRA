import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Ticket {

    private String nomRestaurant;
    private int numeroTicket;
    private String nomClient;
    private String nomarticles;
    private double total;
    private LocalDateTime dateHeureValidation;

    public Ticket(String nomRestaurant, int numeroTicket, String nomClient, String nomarticles, double total,
                  LocalDateTime dateHeureValidation) {
        this.nomRestaurant = nomRestaurant;
        this.numeroTicket = numeroTicket;
        this.nomClient = nomClient;
        this.nomarticles = nomarticles;
        this.total = total;
        this.dateHeureValidation = dateHeureValidation;
    }

    public String getNomRestaurant() { return nomRestaurant; }
    public int getNumeroTicket() { return numeroTicket; }
    public String getNomClient() { return nomClient; }
    public String getNomarticles() { return nomarticles; }
    public double getTotal() { return total; }

    // Fabrique le texte du ticket avec les montants alignés à droite.
    public String generer() {
        String numero = numeroTicket > 0
                ? "Ticket n°" + numeroTicket
                : "Aperçu de commande (non validée)";

        StringBuilder ticket = new StringBuilder();
        ticket.append("==================== ").append(nomRestaurant).append(" ====================\n");
        ticket.append(numero).append("\n");
        ticket.append("Client : ").append(nomClient).append("\n");

        if (dateHeureValidation != null) {
            ticket.append("Date et heure : ")
                    .append(dateHeureValidation.format(
                            DateTimeFormatter.ofPattern("dd/MM/yyyy 'à' HH:mm:ss", Locale.FRANCE)
                    ))
                    .append("\n");
        }

        ticket.append("----------------------------------------------------------------------------\n");
        ticket.append(String.format(Locale.FRANCE, "  %-42s %12s%n", "ARTICLE", "PRIX"));
        ticket.append("----------------------------------------------------------------------------\n");
        ticket.append(nomarticles);
        ticket.append("----------------------------------------------------------------------------\n");
        ticket.append(String.format(Locale.FRANCE, "%-44s %12.2f €%n", "TOTAL", total));
        ticket.append("============================================================================\n");
        return ticket.toString();
    }
}
