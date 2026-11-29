import java.util.*;

public enum ProduitUnitaire implements Article {

    // Accompagnements
    NACHOS("Nachos", "Nachos et fromage", 4.00, Categorie.ACCOMPAGNEMENT),
    FRITES("Frites", "Frites maison", 2.50, Categorie.ACCOMPAGNEMENT),
    BANANA("Banana", "Banane frites", 2.50, Categorie.ACCOMPAGNEMENT),

    // Desserts
    CHURROS("Churros", "Churros sucrés", 3.50, Categorie.DESSERT),
    FLAN("Flan", "Flan maison", 3.00, Categorie.DESSERT),
    TORTA_DE_CIELO("Torta de cielo", "Gâteau mexicain", 3.80, Categorie.DESSERT);

    private final String nom;
    private final String description;
    private final double prix;
    private final Categorie categorie;

    ProduitUnitaire(String nom, String description, double prix, Categorie categorie) {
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
