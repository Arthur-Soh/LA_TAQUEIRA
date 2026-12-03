import java.util.*;

public class ConsoleApp {

    private Restaurant restaurant;
    private Scanner clavier = new Scanner(System.in);

    public ConsoleApp(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    // MENU PRINCIPAL
    public void menuPrincipal() {
        int choix;
        do {
            System.out.println("1 = Client");
            System.out.println("2 = Restaurant");
            System.out.println("0 = Quitter");
            choix = clavier.nextInt();
            if (choix == 1) espaceClient();
            if (choix == 2) espaceRestaurant();
        } while (choix != 0);
    }

    // ESPACE RESTAURANT
    public void espaceRestaurant() {
        int choix;
        do {
            System.out.println("1 = Voir la file");
            System.out.println("2 = Voir un ticket");
            System.out.println("3 = Servir");
            System.out.println("0 = Retour");
            choix = clavier.nextInt();
            try {
                if (choix == 1) {
                    for (Commande c : restaurant.getFileAttente()) {
                        System.out.println("Commande " + c.getNumero() + " : " + c.getNomClient());
                    }
                }
                if (choix == 2) {
                    System.out.println("Numero ?");
                    afficherTicket(restaurant.retrouver(clavier.nextInt()));
                }
                if (choix == 3) {
                    System.out.println("Numero de la commande a servir ?");
                    int numero = clavier.nextInt();
                    System.out.println("Commande " + restaurant.servir(numero).getNumero() + " servie");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } while (choix != 0);
    }

    // ESPACE CLIENT
    public void espaceClient() {
        clavier.nextLine();
        System.out.println("Votre nom ?");
        String nom = clavier.nextLine();

        System.out.println("1 = Sur place");
        System.out.println("2 = A emporter");
        ModeConsommation mode = ModeConsommation.SUR_PLACE;
        if (clavier.nextInt() == 2) mode = ModeConsommation.A_EMPORTER;

        Commande commande = restaurant.demarrerCommande(nom, mode);

        while (true) {
            System.out.println("1 = Voir la carte");
            System.out.println("2 = Ajouter un article");
            System.out.println("3 = Voir le ticket");
            System.out.println("4 = Valider");
            int choix = lireEntier();
            try {
                if (choix == 1) {
                    for (Categorie cat : Categorie.values()) {
                        System.out.println("--- " + cat + " ---");
                        for (Article a : restaurant.getCarte().getParCategorie(cat)) {
                            System.out.println(a.getNom() + " : " + a.getPrix() + " euros");
                        }
                    }
                }
                if (choix == 2)
                {
                    System.out.println("Nom de l'article ?");
                    Article article = restaurant.getCarte()
                            .nouvelExemplaire(clavier.nextLine().trim());
                    if (article instanceof Plat) {
                        personnaliser((Plat) article);
                    }
                    if (article instanceof Menu) {
                        personnaliserMenu((Menu) article);
                    }
                    System.out.println("Quantite ?");
                    commande.ajouter(article, clavier.nextInt());

                    System.out.println("Article ajoute.");
                }
                if (choix == 3) afficherTicket(commande);
                if (choix == 4) {
                    restaurant.valider(commande);
                    System.out.println("Commande validee !");
                    afficherTicket(commande);
                    return;
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }


    // PERSONNALISER UN PLAT
    private void personnaliser(Plat plat) {
        int choix;

        do {
            System.out.println("1 = Ajouter un ingredient");
            System.out.println("2 = Retirer un ingredient");
            System.out.println("0 = C'est bon");

            choix = clavier.nextInt();

            if (choix == 1 || choix == 2) {
                Ingredient[] liste = Ingredient.values();

                for (int i = 0; i < liste.length; i++) {
                    System.out.println(i + " = " + liste[i].getNom());
                }

                try {
                    Ingredient ing = liste[clavier.nextInt()];

                    if (choix == 1) plat.ajouterSupp(ing, 1);
                    if (choix == 2) plat.retirer(ing, 1);

                    System.out.println("OK");

                } catch (Exception e) {
                    System.out.println("Impossible : " + e.getMessage());
                }
            }

        } while (choix != 0);

        clavier.nextLine();
    }
    //Personnaliser Menu
    private void personnaliserMenu(Menu menu) {

        System.out.println("Personnalisation du " + menu.getNom());

        for (ChoixMenu choix : menu.getChoix()) {

            System.out.println("\n--- " + choix.getCategorie() + " ---");
            System.out.println("Veuillez choisir un article :");

            List<Article> autorises = choix.getArticlesAutorises();

            for (Article a : autorises) {
                System.out.println("- " + nomAfficheMenu(a));
            }

            boolean valide = false;

            while (!valide) {

                System.out.println("Votre choix : ");
                String nom = clavier.nextLine().trim();

                try {
                    String nomArticle = nom;
                    if (choix.getCategorie() == Categorie.BOISSON) {
                        for (Article articleAutorise : autorises) {
                            if (nomAfficheMenu(articleAutorise).equalsIgnoreCase(nom)) {
                                nomArticle = articleAutorise.getNom();
                                break;
                            }
                        }
                    }
                    Article selection = menu.choisir(
                            choix.getCategorie(), nomArticle
                    );

                    if (selection instanceof Plat) {
                        personnaliser((Plat) selection);
                    }

                    valide = true;

                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                    System.out.println("Veuillez recommencer.");
                }
            }
        }

        System.out.println("Menu personnalise avec succes !");
    }
    private String nomAfficheMenu(Article article) {
        if (article instanceof Boisson) {
            String nom = article.getNom();
            return nom.replaceAll("\\s+\\d+CL$", "");
        }
        return article.getNom();
    }

    // Afficher le ticket avec les désignations à gauche et les prix à droite.
    private void afficherTicket(Commande commande) {
        StringBuilder articles = new StringBuilder();

        for (LigneCommande ligne : commande.getLignes()) {
            Article article = ligne.getArticle();
            double prixBaseUnitaire = article.getPrix();
            List<String> detailsArticle;

            if (article instanceof Plat) {
                Plat plat = (Plat) article;
                prixBaseUnitaire = plat.getPrixBase();
                detailsArticle = plat.getDetails(ligne.getQuantite());
            } else if (article instanceof Menu) {
                Menu menu = (Menu) article;
                prixBaseUnitaire = menu.getTarifBase();
                detailsArticle = menu.getDetails(ligne.getQuantite());
            } else {
                detailsArticle = article.getDetails();
            }

            ajouterLigneTicket(
                    articles,
                    ligne.getQuantite() + " x " + article.getNom(),
                    String.format(java.util.Locale.FRANCE, "%.2f €", prixBaseUnitaire * ligne.getQuantite())
            );

            for (String detail : detailsArticle) {
                if (detail.contains("\t")) {
                    String[] colonnes = detail.split("\t", 2);
                    ajouterLigneTicket(articles, colonnes[0], colonnes[1]);
                } else {
                    articles.append("    ").append(detail).append("\n");
                }
            }

            articles.append("\n");
        }

        Ticket ticket = new Ticket(
                restaurant.getNom(),
                commande.getNumero(),
                commande.getNomClient(),
                articles.toString(),
                commande.calculerTotal(),
                commande.getDateHeure()
        );
        System.out.println(ticket.generer());
    }

    private void ajouterLigneTicket(StringBuilder texte, String designation, String prix) {
        texte.append(String.format(
                java.util.Locale.FRANCE,
                "  %-42s %12s%n",
                designation,
                prix
        ));
    }

    private int lireEntier() {
        while (!clavier.hasNextInt()) {
            System.out.println("Veuillez entrer un nombre valide.");
            clavier.nextLine();
        }

        int valeur = clavier.nextInt();
        clavier.nextLine();
        return valeur;
    }
}
