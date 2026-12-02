import java.util.*;

public abstract class ProduitCuisine implements Article {

    protected final String nom;
    protected final String description;
    protected final Categorie categorie;

    protected ProduitCuisine(String nom, String description, Categorie categorie) {
        this.nom = nom;
        this.description = description;
        this.categorie = categorie;
    }

    @Override
    public String getNom()
    {
        return nom;
    }

    @Override
    public Categorie getCategorie() {
        return categorie;
    }

    @Override
    public List<String> getDetails() {
        return List.of(description);
    }

    public String getDescription() {
        return description;
    }
}