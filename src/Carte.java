import java.util.ArrayList;
import java.util.List;

public class Carte {
    private final List<Article> articles;

    public Carte(List<Article> articles) {
        this.articles = new ArrayList<>(articles);
    }

    public void ajouter(Article article) {
        articles.add(article);
    }

    // Retourne une COPIE de l'article de la carte portant ce nom, prête à être modifiée par un client. 
    public Article nouvelExemplaire(String nom) {
        for (Article a : articles) {
            if (a.getNom().equalsIgnoreCase(nom)) {
                return a.copier();
            }

        }
        throw new IllegalArgumentException("« " + nom + " » n'existe pas sur la carte.");
    }
    // Parcourt la liste des articles et retourne uniquement ceux qui appartiennent à la catégorie spécifiée 
    public List<Article> getParCategorie(Categorie categorie) {
        List<Article> resultat = new ArrayList<>();
        for (Article a : articles) {
            if (a.getCategorie() == categorie) {
                resultat.add(a);
            }
        }
        return resultat;
    }
    // Parcourt la liste des articles et retourne uniquement ceux qui sont des objets de type Menu
    public List<Menu> getMenus() {
        List<Menu> menus = new ArrayList<>();
        for (Article a : articles) {
            if (a instanceof Menu) {
                menus.add((Menu) a);
            }
        }
        return menus;
    }
}
