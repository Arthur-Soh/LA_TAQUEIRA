import java.util.Scanner;

public class ConsoleApp {

    private Restaurant restaurant;   
    private Scanner clavier;         // sert à lire ce que l'utilisateur tape

    // Constructeur : on relie l'écran au restaurant et on prépare le clavier
    public ConsoleApp(Restaurant restaurant) {
        this.restaurant = restaurant;
        this.clavier = new Scanner(System.in);
    }

    // Menu principal : l'utilisateur choisit l'espace client ou l'espace restaurant
    // On recommence tant qu'il ne tape pas 0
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

    // Espace restaurant : voir la file, voir un ticket, servir une commande
    // On recommence tant que l'utilisateur ne tape pas 0
    public void espaceRestaurant() {
        int choix = 0;

        do {
            System.out.println("1 = Voir la file");
            System.out.println("2 = Voir un ticket");
            System.out.println("3 = Servir");
            System.out.println("0 = Retour");

            choix = clavier.nextInt();

            try {
                // 1 : on affiche toutes les commandes qui attendent
                if (choix == 1) {
                    for (Commande c : restaurant.getFileAttente()) {
                        System.out.println("Commande " + c.getNumero() + " : " + c.getNomClient());
                    }
                }

                // 2 : on cherche une commande avec son numéro et on affiche son ticket
                if (choix == 2) {
                    System.out.println("Numero ?");
                    int numero = clavier.nextInt();
                    Commande c = restaurant.retrouver(numero);
                    Ticket ticket = new Ticket(restaurant.getNom(), c.getNumero(), c.getNomClient(), "", c.calculerTotal());
                    System.out.println(ticket.generer());
                }

                // 3 : on sert la première commande de la file
                if (choix == 3) {
                    Commande c = restaurant.servirProchaine();
                    System.out.println("Commande " + c.getNumero() + " servie");
                }

            } catch (Exception e) {
                // En cas d'erreur (file vide, numéro introuvable...), on affiche le message sans planter
                System.out.println(e.getMessage());
            }
        } while (choix != 0);
    }

    // Espace client : le client crée sa commande, ajoute des articles, puis valide ou abandonne
    public void espaceClient() {
        clavier.nextLine();   // vide le retour à la ligne laissé par nextInt()

        // On demande le nom du client
        System.out.println("Votre nom ?");
        String nom = clavier.nextLine();

        // On demande s'il mange sur place ou à emporter
        System.out.println("1 = Sur place, 2 = A emporter");
        int choixMode = clavier.nextInt();

        ModeConsommation mode = ModeConsommation.SUR_PLACE;
        if (choixMode == 2) {
            mode = ModeConsommation.A_EMPORTER;
        }

        // On crée la commande du client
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
                // 1 : on affiche la carte, catégorie par catégorie
                if (choix == 1) {
                    for (Categorie categorie : Categorie.values()) {
                        System.out.println("--- " + categorie + " ---");
                        for (Article a : restaurant.getCarte().getParCategorie(categorie)) {
                            System.out.println(a.getNom() + " : " + a.getPrix() + " euros");
                        }
                    }
                }

                // 2 : le client choisit un article et une quantité, on l'ajoute à sa commande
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

                // 3 : on affiche le total, calculé par la commande
                if (choix == 3) {
                    System.out.println("Total : " + commande.calculerTotal() + " euros");
                }

                // 4 : on valide ; si ça marche, on sort de l'espace client
                if (choix == 4) {
                    restaurant.valider(commande);
                    System.out.println("Commande validee. Votre numero : " + commande.getNumero());
                    return;
                }

                // 5 : on abandonne la commande
                if (choix == 5) {
                    restaurant.abandonner(commande);
                    System.out.println("Commande abandonnee.");
                }

            } catch (Exception e) {
                // En cas d'erreur (article inconnu, commande vide...), on affiche le message sans planter
                System.out.println(e.getMessage());
            }
        } while (choix != 5);
    }
}