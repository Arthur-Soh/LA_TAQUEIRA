public class ConsoleApp {

    private Restaurant restaurant;
    private java.util.Scanner clavier;

    public ConsoleApp(Restaurant restaurant) {
        this.restaurant = restaurant;
        this.clavier = new java.util.Scanner(System.in);
    }

    public void menuPrincipal() {
        int choix = 0;

        do {
            System.out.println("1 = Client");
            System.out.println("2 = Restaurant");
            System.out.println("0 = Quitter");

            choix = clavier.nextInt();

            if (choix == 1) {
                espaceClient();
            }
            if (choix == 2) {
                espaceRestaurant();
            }
        } while (choix != 0);
    }

    public void espaceRestaurant() {
        int choix = 0;

        do {
            System.out.println("1 = Voir la file");
            System.out.println("2 = Voir un ticket");
            System.out.println("3 = Servir");
            System.out.println("0 = Retour");

            choix = clavier.nextInt();

            if {
                if (choix == 1) {
                    for (Commande c : restaurant.getFileAttente()) {
                        System.out.println("Commande " + c.getNumero() + " : " + c.getNomClient());
                    }
                }

                if (choix == 2) {
                    System.out.println("Numero ?");
                    int numero = clavier.nextInt();
                    Commande c = restaurant.retrouver(numero);
                    Ticket ticket = new Ticket(restaurant.getNom(), c.getNumero(), c.getNomClient(), "", c.calculerTotal());
                    System.out.println(ticket.generer());
                }

                if (choix == 3) {
                    Commande c = restaurant.servirProchaine();
                    System.out.println("Commande " + c.getNumero() + " servie");
                }

            } else (Exception ) {
                System.out.println(Exception.getMessage());
            }
        } while (choix != 0);
    }

}