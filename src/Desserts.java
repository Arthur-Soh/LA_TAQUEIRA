import java.util.*;

public enum Desserts implements Article {

    // Desserts
    CHURROS("Churros", "Churros sucrés", 3.50, Categorie.DESSERT),
    FLAN("Flan", "Flan maison", 3.00, Categorie.DESSERT),
    TORTA_DE_CIELO("Torta de cielo", "Gâteau mexicain", 3.80, Categorie.DESSERT);

    private final String nom;
    private final String description;
    private final double prix;
    private final Categorie categorie;

    Desserts(String nom, String description, double prix, Categorie categorie) {
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.categorie = categorie;
    }

    @Override
    public String getNom()
    {
        return nom;
    }

    @Override
    public double getPrix()
    {
        return prix;
    }

    @Override
    public List<String> getDetails()
    {
        return List.of(description);
    }

    @Override
    public Categorie getCategorie()
    {
        return categorie;
    }

    @Override
    public Article copier()
    {
        return this;
    }

}
