public class Ticket {
    private String nomRestaurant;
    private int numeroTicket;
    private String nomClient;
    private String nomarticles;
    private double total;



    public Ticket(String nomRestaurant , int numeroTicket, String nomClient , String nomarticles, double total){
        this.nomRestaurant = nomRestaurant;
        this.numeroTicket = numeroTicket;
        this.nomClient = nomClient;
        this.nomarticles = nomarticles;
        this.total = total;
    }

     public String getNomRestaurant() {
        return nomRestaurant;
    }

    public int getNumero() {
        return numero;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getnomClient() {
        return nomclient;
    }

    public ModeConsommation getMode() {
        return mode;
    }

    public String getArticles() {
        return articles;
    }

    public double getTotal() {
        return total;
    }

    return nomRestaurant + numeroTicket + + nomClient   + nomarticles + total;

}
