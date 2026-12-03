import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.io.InputStream;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class TaqueriaFXApp extends Application {

    private static Restaurant restaurantInstance;

    private Restaurant restaurant;
    private Commande commandeEnCours;
    private Categorie categorieActive = Categorie.PLAT;
    private String filtreRecherche = "";

    private FlowPane grilleProduitsPane;
    private VBox panierLignesBox;
    private Label totalLabel;
    private Label sousTotalLabel;
    private Label clientInfoLabel;

    public static void lancer(Restaurant restaurant, String[] args) {
        restaurantInstance = restaurant;
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        this.restaurant = restaurantInstance;
        if (this.restaurant == null) {
            throw new IllegalStateException("Veuillez initialiser le Restaurant via TaqueriaFXApp.lancer(restaurant, args).");
        }

        BorderPane root = new BorderPane();
        root.getStyleClass().add("root-pane");

        root.setTop(creerHeader());
        root.setCenter(creerZoneCatalogue());
        root.setRight(creerPanierPanel());

        Scene scene = new Scene(root, 1240, 780);
        if (getClass().getResource("/style.css") != null) {
            scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        }

        primaryStage.setTitle("LA TAQUERÍA — Borne de commande");
        primaryStage.setScene(scene);
        primaryStage.show();

        demarrerNouvelleSession();
        rafraichirCatalogue();
        rafraichirPanier();
    }

    // --- EN-TÊTE ---
    private HBox creerHeader() {
        HBox header = new HBox(16);
        header.getStyleClass().add("header-banner");
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(16, 28, 16, 28));

        Label logo = new Label("🌮  LA TAQUERÍA");
        logo.getStyleClass().add("header-title");

        // Affiche une miniature de bannière si /images/banniere.(jpg|jpeg|png) est présente
        Image banniereImg = chargerImageFlexible("banniere");
        if (banniereImg != null) {
            ImageView banniereView = new ImageView(banniereImg);
            banniereView.setFitHeight(44);
            banniereView.setPreserveRatio(true);
            Rectangle clip = new Rectangle(78, 44);
            clip.setArcWidth(12);
            clip.setArcHeight(12);
            banniereView.setClip(clip);
            logo.setGraphic(banniereView);
            logo.setGraphicTextGap(14);
        }

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        clientInfoLabel = new Label();
        clientInfoLabel.getStyleClass().add("client-badge");

        Button btnChangerClient = new Button("Nouvelle session");
        btnChangerClient.getStyleClass().add("btn-header-secondary");
        btnChangerClient.setOnAction(e -> {
            demarrerNouvelleSession();
            rafraichirPanier();
        });

        header.getChildren().addAll(logo, spacer, clientInfoLabel, btnChangerClient);
        return header;
    }

    // --- CATALOGUE & ONGLETS ---
    private VBox creerZoneCatalogue() {
        VBox centre = new VBox(16);
        centre.setPadding(new Insets(18, 18, 18, 24));

        HBox barreNavigation = new HBox(10);
        barreNavigation.setAlignment(Pos.CENTER_LEFT);

        TextField champRecherche = new TextField();
        champRecherche.setPromptText("🔍 Rechercher un produit...");
        champRecherche.getStyleClass().add("search-field");
        champRecherche.setPrefWidth(230);
        champRecherche.textProperty().addListener((obs, ancien, nouveau) -> {
            filtreRecherche = nouveau.trim().toLowerCase();
            rafraichirCatalogue();
        });

        HBox ongletsBox = new HBox(8);
        ongletsBox.setAlignment(Pos.CENTER_LEFT);
        List<Button> boutonsCategories = new ArrayList<>();

        for (Categorie cat : Categorie.values()) {
            Button btnCat = new Button(cat.name());
            btnCat.getStyleClass().add("cat-pill");
            if (cat == categorieActive) {
                btnCat.getStyleClass().add("cat-pill-active");
            }

            btnCat.setOnAction(e -> {
                categorieActive = cat;
                for (Button b : boutonsCategories) {
                    b.getStyleClass().remove("cat-pill-active");
                }
                btnCat.getStyleClass().add("cat-pill-active");
                rafraichirCatalogue();
            });

            boutonsCategories.add(btnCat);
            ongletsBox.getChildren().add(btnCat);
        }

        barreNavigation.getChildren().addAll(champRecherche, ongletsBox);

        grilleProduitsPane = new FlowPane();
        grilleProduitsPane.setHgap(18);
        grilleProduitsPane.setVgap(18);
        grilleProduitsPane.setPadding(new Insets(4, 4, 16, 4));

        ScrollPane scrollCatalogue = new ScrollPane(grilleProduitsPane);
        scrollCatalogue.setFitToWidth(true);
        scrollCatalogue.getStyleClass().add("clean-scroll");
        VBox.setVgrow(scrollCatalogue, Priority.ALWAYS);

        centre.getChildren().addAll(barreNavigation, scrollCatalogue);
        return centre;
    }

    private void rafraichirCatalogue() {
        grilleProduitsPane.getChildren().clear();
        List<Article> articles = restaurant.getCarte().getParCategorie(categorieActive);

        for (Article article : articles) {
            if (!filtreRecherche.isEmpty() && !article.getNom().toLowerCase().contains(filtreRecherche)) {
                continue;
            }
            grilleProduitsPane.getChildren().add(creerCarteProduit(article));
        }
    }

    private VBox creerCarteProduit(Article article) {
        VBox carte = new VBox(10);
        carte.getStyleClass().add("product-card");
        carte.setPrefWidth(250);
        carte.setPadding(new Insets(12));

        StackPane visuelContainer = creerVisuelProduit(article);

        Label nomLabel = new Label(article.getNom());
        nomLabel.getStyleClass().add("product-title");
        nomLabel.setWrapText(true);

        String details = article.getDetails().isEmpty()
                ? "Spécialité " + article.getCategorie().name().toLowerCase()
                : String.join(" • ", article.getDetails());
        Label descLabel = new Label(details);
        descLabel.getStyleClass().add("product-desc");
        descLabel.setWrapText(true);
        descLabel.setMinHeight(34);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        HBox basCarte = new HBox();
        basCarte.setAlignment(Pos.CENTER_LEFT);

        Label prixLabel = new Label(String.format(Locale.FRANCE, "%.2f €", article.getPrix()));
        prixLabel.getStyleClass().add("product-price");

        Region hSpacer = new Region();
        HBox.setHgrow(hSpacer, Priority.ALWAYS);

        Button btnAjouter = new Button("+ Ajouter");
        btnAjouter.getStyleClass().add("btn-ajouter");
        btnAjouter.setOnAction(e -> ajouterArticleAvecPersonnalisation(article));

        basCarte.getChildren().addAll(prixLabel, hSpacer, btnAjouter);
        carte.getChildren().addAll(visuelContainer, nomLabel, descLabel, spacer, basCarte);
        return carte;
    }

    private StackPane creerVisuelProduit(Article article) {
        StackPane container = new StackPane();
        container.getStyleClass().add("product-image-box");
        container.setPrefSize(226, 130);
        container.setMaxSize(226, 130);

        String baseNom = normaliserNomFichier(article.getNom());
        Image image = chargerImageFlexible(baseNom);

        // Si aucune image spécifique n'existe pour un Plat, tente l'image générique "tacos"
        if (image == null && article.getCategorie() == Categorie.PLAT) {
            image = chargerImageFlexible("taco");
        }

        if (image != null) {
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(226);
            imageView.setFitHeight(130);
            imageView.setPreserveRatio(false);

            Rectangle clip = new Rectangle(226, 130);
            clip.setArcWidth(16);
            clip.setArcHeight(16);
            imageView.setClip(clip);

            container.getChildren().add(imageView);
        } else {
            Label placeholder = new Label(iconeParCategorie(article.getCategorie()) + "  " + article.getNom());
            placeholder.getStyleClass().add("image-placeholder-text");
            placeholder.setWrapText(true);
            placeholder.setAlignment(Pos.CENTER);
            container.getChildren().add(placeholder);
        }
        return container;
    }

    private Image chargerImageFlexible(String nomBase) {
        for (String ext : List.of(".jpg", ".jpeg", ".png")) {
            InputStream stream = getClass().getResourceAsStream("/images/" + nomBase + ext);
            if (stream != null) {
                return new Image(stream);
            }
        }
        return null;
    }

    private String normaliserNomFichier(String nom) {
        String sansAccents = Normalizer.normalize(nom, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
        return sansAccents.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "_")
                .replaceAll("^_|_$", "");
    }

    private String iconeParCategorie(Categorie cat) {
        return switch (cat) {
            case PLAT -> "🌮";
            case MENU -> "🍱";
            case ACCOMPAGNEMENT -> "🧀";
            case BOISSON -> "🥤";
            case DESSERT -> "🍩";
        };
    }

    // --- PANIER LATÉRAL DROIT ---
    private VBox creerPanierPanel() {
        VBox panier = new VBox(14);
        panier.getStyleClass().add("cart-panel");
        panier.setPrefWidth(360);
        panier.setPadding(new Insets(20));

        Label titrePanier = new Label("Votre Commande 🛍️");
        titrePanier.getStyleClass().add("cart-title");

        panierLignesBox = new VBox(10);
        ScrollPane scrollPanier = new ScrollPane(panierLignesBox);
        scrollPanier.setFitToWidth(true);
        scrollPanier.getStyleClass().add("clean-scroll");
        VBox.setVgrow(scrollPanier, Priority.ALWAYS);

        Separator sep = new Separator();

        HBox ligneSousTotal = new HBox();
        Label lblST = new Label("Sous-total HT :");
        lblST.getStyleClass().add("cart-subtext");
        Region sp1 = new Region();
        HBox.setHgrow(sp1, Priority.ALWAYS);
        sousTotalLabel = new Label("0,00 €");
        sousTotalLabel.getStyleClass().add("cart-subtext");
        ligneSousTotal.getChildren().addAll(lblST, sp1, sousTotalLabel);

        HBox ligneTotal = new HBox();
        ligneTotal.setAlignment(Pos.CENTER_LEFT);
        Label lblTot = new Label("Total TTC :");
        lblTot.getStyleClass().add("cart-total-label");
        Region sp2 = new Region();
        HBox.setHgrow(sp2, Priority.ALWAYS);
        totalLabel = new Label("0,00 €");
        totalLabel.getStyleClass().add("cart-total-price");
        ligneTotal.getChildren().addAll(lblTot, sp2, totalLabel);

        Button btnValider = new Button("Valider la commande");
        btnValider.getStyleClass().add("btn-valider");
        btnValider.setMaxWidth(Double.MAX_VALUE);
        btnValider.setOnAction(e -> validerCommande());

        panier.getChildren().addAll(titrePanier, scrollPanier, sep, ligneSousTotal, ligneTotal, btnValider);
        return panier;
    }

    private void rafraichirPanier() {
        panierLignesBox.getChildren().clear();
        if (commandeEnCours == null) return;

        List<LigneCommande> lignes = commandeEnCours.getLignes();
        if (lignes.isEmpty()) {
            Label vide = new Label("Votre panier est vide.\nSélectionnez vos taco à gauche !");
            vide.getStyleClass().add("cart-empty");
            panierLignesBox.getChildren().add(vide);
        } else {
            for (int i = 0; i < lignes.size(); i++) {
                final int index = i;
                LigneCommande ligne = lignes.get(i);

                HBox row = new HBox(10);
                row.getStyleClass().add("cart-item-row");
                row.setAlignment(Pos.CENTER_LEFT);
                row.setPadding(new Insets(8, 6, 8, 6));

                VBox infos = new VBox(3);
                Label nom = new Label(ligne.getQuantite() + "x " + ligne.getArticle().getNom());
                nom.getStyleClass().add("cart-item-name");
                nom.setWrapText(true);

                Label prix = new Label(String.format(Locale.FRANCE, "%.2f €", ligne.getSousTotal()));
                prix.getStyleClass().add("cart-item-price");
                infos.getChildren().addAll(nom, prix);

                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);

                Button btnMoins = new Button("−");
                btnMoins.getStyleClass().add("qty-btn");
                btnMoins.setOnAction(e -> {
                    if (ligne.getQuantite() > 1) {
                        commandeEnCours.modifierQuantite(index, ligne.getQuantite() - 1);
                    } else {
                        commandeEnCours.supprimer(index);
                    }
                    rafraichirPanier();
                });

                Button btnPlus = new Button("+");
                btnPlus.getStyleClass().add("qty-btn");
                btnPlus.setOnAction(e -> {
                    commandeEnCours.modifierQuantite(index, ligne.getQuantite() + 1);
                    rafraichirPanier();
                });

                row.getChildren().addAll(infos, spacer, btnMoins, btnPlus);
                panierLignesBox.getChildren().add(row);
            }
        }

        double total = commandeEnCours.calculerTotal();
        sousTotalLabel.setText(String.format(Locale.FRANCE, "%.2f €", total / 1.10));
        totalLabel.setText(String.format(Locale.FRANCE, "%.2f €", total));
    }

    // --- PERSONNALISATION & DIALOGUES ---
    private void ajouterArticleAvecPersonnalisation(Article modele) {
        try {
            Article copie = restaurant.getCarte().nouvelExemplaire(modele.getNom());

            if (copie instanceof Plat plat) {
                if (!personnaliserPlatDialog(plat)) return;
            } else if (copie instanceof Menu menu) {
                if (!personnaliserMenuDialog(menu)) return;
            }

            commandeEnCours.ajouter(copie, 1);
            rafraichirPanier();
        } catch (Exception ex) {
            afficherAlerte("Impossible d'ajouter l'article", ex.getMessage());
        }
    }

    private boolean personnaliserPlatDialog(Plat plat) {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Personnaliser votre plat");
        dialog.setHeaderText("Composez votre " + plat.getNom());
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(14);
        grid.setVgap(10);
        grid.setPadding(new Insets(16));

        Ingredient[] ingredients = Ingredient.values();
        CheckBox[] checkBoxes = new CheckBox[ingredients.length];

        for (int i = 0; i < ingredients.length; i++) {
            Ingredient ing = ingredients[i];
            String texte = ing.getNom() + (ing.getprixSupp() > 0
                    ? String.format(Locale.FRANCE, " (+%.2f €)", ing.getprixSupp())
                    : " (Inclus)");
            checkBoxes[i] = new CheckBox(texte);
            grid.add(checkBoxes[i], i % 2, i / 2);
        }

        dialog.getDialogPane().setContent(grid);
        Optional<ButtonType> result = dialog.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            for (int i = 0; i < ingredients.length; i++) {
                if (checkBoxes[i].isSelected()) {
                    plat.ajouterSupp(ingredients[i], 1);
                }
            }
            return true;
        }
        return false;
    }

    @SuppressWarnings("unchecked")
    private boolean personnaliserMenuDialog(Menu menu) {
        for (ChoixMenu choixMenu : menu.getChoix()) {
            List<Article> autorises = choixMenu.getArticlesAutorises();
            if (autorises.isEmpty()) continue;

            ChoiceDialog<Article> choiceDialog = new ChoiceDialog<>(autorises.get(0), autorises);
            choiceDialog.setTitle("Composition du " + menu.getNom());
            choiceDialog.setHeaderText("Étape : " + choixMenu.getCategorie());
            choiceDialog.setContentText("Votre choix :");

            ComboBox<Article> combo = (ComboBox<Article>) ((GridPane) choiceDialog.getDialogPane().getContent()).getChildren().get(1);
            combo.setCellFactory(lv -> new ListCell<>() {
                @Override
                protected void updateItem(Article item, boolean empty) {
                    super.updateItem(item, empty);
                    setText(empty || item == null ? "" : item.getNom());
                }
            });
            combo.setButtonCell(new ListCell<>() {
                @Override
                protected void updateItem(Article item, boolean empty) {
                    super.updateItem(item, empty);
                    setText(empty || item == null ? "" : item.getNom());
                }
            });

            Optional<Article> selection = choiceDialog.showAndWait();
            if (selection.isEmpty()) return false;

            Article choisi = menu.choisir(choixMenu.getCategorie(), selection.get().getNom());
            if (choisi instanceof Plat platChoisi) {
                if (!personnaliserPlatDialog(platChoisi)) return false;
            }
        }
        return true;
    }

    private void demarrerNouvelleSession() {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Bienvenue chez " + restaurant.getNom());
        dialog.setHeaderText("Nouvelle commande");
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK);

        VBox box = new VBox(10);
        box.setPadding(new Insets(16));

        TextField nomField = new TextField("Client");
        ComboBox<ModeConsommation> modeCombo = new ComboBox<>();
        modeCombo.getItems().addAll(ModeConsommation.values());
        modeCombo.setValue(ModeConsommation.SUR_PLACE);

        box.getChildren().addAll(
                new Label("Votre prénom :"), nomField,
                new Label("Mode de consommation :"), modeCombo
        );
        dialog.getDialogPane().setContent(box);
        dialog.showAndWait();

        String nomClient = nomField.getText().trim().isEmpty() ? "Client" : nomField.getText().trim();
        ModeConsommation mode = modeCombo.getValue();

        this.commandeEnCours = restaurant.demarrerCommande(nomClient, mode);
        this.clientInfoLabel.setText("👤 " + nomClient + "  •  " + mode);
    }

    // --- GÉNÉRATION DU TICKET (IDENTIQUE À ConsoleApp.afficherTicket) ---
    private void validerCommande() {
        try {
            restaurant.valider(commandeEnCours);

            String texteTicketComplet = genererTexteTicket(commandeEnCours);

            TextArea ticketArea = new TextArea(texteTicketComplet);
            ticketArea.setEditable(false);
            ticketArea.setWrapText(false);
            ticketArea.setStyle("-fx-font-family: 'Consolas', 'Courier New', monospace; -fx-font-size: 13px;");
            ticketArea.setPrefWidth(560);
            ticketArea.setPrefHeight(420);

            Alert confirmation = new Alert(Alert.AlertType.INFORMATION);
            confirmation.setTitle("Commande validée !");
            confirmation.setHeaderText("Merci " + commandeEnCours.getNomClient() + " — Ticket n°" + commandeEnCours.getNumero());
            confirmation.getDialogPane().setContent(ticketArea);
            confirmation.getDialogPane().setMinWidth(600);
            confirmation.showAndWait();

            demarrerNouvelleSession();
            rafraichirPanier();
        } catch (Exception ex) {
            afficherAlerte("Validation impossible", ex.getMessage());
        }
    }

    private String genererTexteTicket(Commande commande) {
        StringBuilder articles = new StringBuilder();

        for (LigneCommande ligne : commande.getLignes()) {
            Article article = ligne.getArticle();
            double prixBaseUnitaire = article.getPrix();
            List<String> detailsArticle;

            if (article instanceof Plat plat) {
                prixBaseUnitaire = plat.getPrixBase();
                detailsArticle = plat.getDetails(ligne.getQuantite());
            } else if (article instanceof Menu menu) {
                prixBaseUnitaire = menu.getTarifBase();
                detailsArticle = menu.getDetails(ligne.getQuantite());
            } else {
                detailsArticle = article.getDetails();
            }

            ajouterLigneTicket(
                    articles,
                    ligne.getQuantite() + " x " + article.getNom(),
                    String.format(Locale.FRANCE, "%.2f €", prixBaseUnitaire * ligne.getQuantite())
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
        return ticket.generer();
    }

    private void ajouterLigneTicket(StringBuilder texte, String designation, String prix) {
        texte.append(String.format(
                Locale.FRANCE,
                "  %-42s %12s%n",
                designation,
                prix
        ));
    }

    private void afficherAlerte(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}