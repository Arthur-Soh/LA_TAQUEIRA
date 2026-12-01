public class LigneCommande {
    private final Article article;
    private int quantite;

    public LigneCommande(Article article, int quantite) {
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantité doit être strictement positive.");
        }
        this.article = article;
        this.quantite = quantite;
    }

    //-------------Getters & Setters--------------
    public Article getArticle() {
        return article;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int qte) {
        if (qte <= 0) {
            throw new IllegalArgumentException("La quantité doit être strictement positive.");
        }
        this.quantite = qte;
    }

    public double getSousTotal() {
        return article.getPrix() * quantite;
    }
}
