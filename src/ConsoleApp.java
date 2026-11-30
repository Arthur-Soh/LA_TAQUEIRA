public class ConsoleApp {

    private Restaurant restaurant;
    private Scanner clavier;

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
        public void espaceClient() {
        clavier.nextLine();

        System.out.println("Votre nom ?");
        String nom = clavier.nextLine();

        System.out.println("1 = Sur place, 2 = A emporter");
        int choixMode = clavier.nextInt();

        ModeConsommation mode = ModeConsommation.SUR_PLACE;
        if (choixMode == 2) {
            mode = ModeConsommation.A_EMPORTER;
        }

        Commande commande = restaurant.demarrerCommande(nom, mode);

        int choix = 0;

        do {
            System.out.println("1 = Voir la carte");
            System.out.println("2 = Ajouter un article");
            System.out.println("3 = Voir le total");
            System.out.println("4 = Valider");
            System.out.println("5 = Abandonner");

            choix = clavier.nextInt();

            try {
                if (choix == 1) {
                    for (Categorie categorie : Categorie.values()) {
                        System.out.println("--- " + categorie + " ---");
                        for (Article a : restaurant.getCarte().getParCategorie(categorie)) {
                            System.out.println(a.getNom() + " : " + a.getPrix() + " €");
                        }
                    }
                }

                if (choix == 2) {
                    clavier.nextLine();
                    System.out.println("Nom de l'article ?");
                    String nomArticle = clavier.nextLine();
                    System.out.println("Quantite ?");
                    int quantite = clavier.nextInt();

                    Article article = restaurant.getCarte().nouvelExemplaire(nomArticle);
                    commande.ajouter(article, quantite);
                    System.out.println("Article ajoute.");
                }

                if (choix == 3) {
                    System.out.println("Total : " + commande.calculerTotal() + " €");
                }

                if (choix == 4) {
                    restaurant.valider(commande);
                    System.out.println("Commande validee. Votre numero : " + commande.getNumero());
                    return;
                }

                if (choix == 5) {
                    restaurant.abandonner(commande);
                    System.out.println("Commande abandonnee.");
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } while (choix != 5);
    }

}