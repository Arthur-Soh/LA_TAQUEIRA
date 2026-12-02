public class Ticket {
    private final String nomRestaurant;
    private final int numeroTicket;
    private final String nomClient;
    private final String nomArticles;
    private final double total;

    public Ticket(String nomRestaurant, int numeroTicket, String nomClient, String nomArticles, double total) {
        this.nomRestaurant = nomRestaurant;
        this.numeroTicket = numeroTicket;
        this.nomClient = nomClient;
        this.nomArticles = nomArticles;
        this.total = total;
    }

    public String getNomRestaurant() {
        return nomRestaurant;
    }

    public int getNumero() {
        return numeroTicket;
    }

    public String getNomClient() {
        return nomClient;
    }

    public String getArticles() {
        return nomArticles;
    }

    public double getTotal() {
        return total;
    }

    public String generer() {
        return nomRestaurant +
                "\n" + "Commande n°" + numeroTicket + "\n"
                + "Client : " + nomClient + "\n"
                + nomArticles
                + String.format("Total : %.2f €", total);
    }
}