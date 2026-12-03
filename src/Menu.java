
import java.util.*;

public class Menu implements Article {
    private final String nom;
    private final double tarif;
    private final List<ChoixMenu> choix;


    public Menu(String nom, double tarif, List<ChoixMenu> choix) {
        this.nom = nom;
        this.tarif = tarif;
        this.choix = new ArrayList<>(choix);
    }

    // Sélectionne, dans la catégorie demandée, l'article portant ce nom. Retourne l'exemplaire choisi (une copie), ce qui permet de le personnaliser ensuite.
    //
    public Article choisir(Categorie categorie, String nom) {
        for (ChoixMenu c : choix) {
            if (c.getCategorie() == categorie) {
                for (Article autorise : c.getArticlesAutorises()) {
                    if (autorise.getNom().equalsIgnoreCase(nom)) {
                        Article exemplaire = autorise.copier();
                        c.choisir(exemplaire);
                        return exemplaire;
                    }
                }
                throw new IllegalArgumentException(
                        "« " + nom + " » n'est pas disponible dans ce menu (" + categorie + ").");
            }
        }
        throw new IllegalArgumentException("Ce menu ne contient pas de choix « " + categorie + " ».");
    }

    // Verifie (renvoie true) si le choix a ete totalement fait

    public boolean estComplet() {
        for (ChoixMenu c : choix) {
            if (!c.estComplete()) {
                return false;
            }
        }
        return true;
    }

    // Recuperer les composants du menu choisi

    public List<ChoixMenu> getChoix() {
        return new ArrayList<>(choix);
    }

    @Override
    public String getNom() {
        return nom;
    }

    public double getTarifBase() {
        return tarif;
    }

    @Override
    public double getPrix()
    {
        double total = tarif;   // tarif fixe du menu de base
        for (ChoixMenu c : choix) {
            // + les suppléments des plats personnalisés (les autres articles sont inclus dans le tarif)
            if (c.getSelection() instanceof Plat) {
                total += ((Plat) c.getSelection()).getSupplements();
            }
        }
        return total;
    }

    // Details du ChoixMenu

    @Override
    public List<String> getDetails() {
        return getDetails(1);
    }

    // Transmet la quantité du menu aux plats afin de détailler correctement les suppléments.
    public List<String> getDetails(int multiplicateur) {
        List<String> details = new ArrayList<>();
        for (ChoixMenu c : choix) {
            Article s = c.getSelection();
            if (s == null) {
                details.add(c.getCategorie() + " : (non choisi)");
            } else {
                details.add(c.getCategorie() + " : " + s.getNom());
                for (String d : s.getDetails()) {
                    details.add("    " + d);
                }
            }
        }
        return details;
    }

    @Override
    public Categorie getCategorie() {
        return Categorie.MENU;
    }

    // Crée une copie du Menu Pour ne pas affecter le Menu principal

    @Override
    public Article copier() {
        List<ChoixMenu> copies = new ArrayList<>();
        for (ChoixMenu c : choix) {
            copies.add(c.copier());
        }
        return new Menu(nom, tarif, copies);
    }
}
