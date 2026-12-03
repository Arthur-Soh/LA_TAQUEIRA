import java.util.ArrayList;
import java.util.List;

    public class ChoixMenu {
        private final Categorie categorie;
        private final List<Article> articlesAutorises;
        private Article selection;   // null tant que le client n'a pas choisi

        public ChoixMenu(Categorie categorie, List<Article> articlesAutorises) {
            this.categorie = categorie;
            this.articlesAutorises = new ArrayList<>(articlesAutorises);
        }

        public void choisir(Article article) {
            boolean autorise = false;
            for (Article a : articlesAutorises) {
                if (a.getNom().equalsIgnoreCase(article.getNom())) {
                    autorise = true;
                    break;
                }
            }
            if (!autorise) {
                throw new IllegalArgumentException(
                        article.getNom() + " n'est pas autorisé dans ce choix (" + categorie + ").");
            }
            this.selection = article;
        }

        public boolean estComplete() {
            return selection != null;
        }

        public Categorie getCategorie() {
            return categorie;
        }

        public List<Article> getArticlesAutorises() {
            return new ArrayList<>(articlesAutorises);
        }

        public Article getSelection() {
            return selection;
        }

        // Copie utilisée par Menu.copier() : le choix est dupliqué, ainsi que l'éventuelle sélection.

        ChoixMenu copier() {
            ChoixMenu copie = new ChoixMenu(categorie, articlesAutorises);
            if (selection != null) {
                copie.selection = selection.copier();
            }
            return copie;
        }
    }
