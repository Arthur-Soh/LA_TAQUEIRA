public class Ticket {

    private String nomRestaurant;
    private int numeroTicket;
    private String nomClient;
    private String nomarticles;
    private double total;

    public Ticket(String nomRestaurant, int numeroTicket, String nomClient, String nomarticles, double total) {
        this.nomRestaurant = nomRestaurant;
        this.numeroTicket = numeroTicket;
        this.nomClient = nomClient;
        this.nomarticles = nomarticles;
        this.total = total;
    }

    public String getNomRestaurant() {
        return nomRestaurant;
    }

    public int getNumeroTicket() {
        return numeroTicket;
    }

    public String getNomClient() {
        return nomClient;
    }

    public String getNomarticles() {
        return nomarticles;
    }

    public double getTotal() {
        return total;
    }

    // Fabrique le texte du ticket
    public String generer() {
        return "===== " + nomRestaurant + " =====\n"
             + "Ticket n°" + numeroTicket + "\n"
             + "Client : " + nomClient + "\n"
             + "-----------------------\n"
             + nomarticles
             + "-----------------------\n"
             + "TOTAL : " + total + " euros\n";
    }
}