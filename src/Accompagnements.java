import java.util.*;
public enum Accompagnements implements Article {

    // Accompagnements
    NACHOS("Nachos", "Nachos et fromage", 4.00, Categorie.ACCOMPAGNEMENT),
    FRITES("Frites", "Frites maison", 2.50, Categorie.ACCOMPAGNEMENT),
    BANANA("Banana", "Banane frites", 2.50, Categorie.ACCOMPAGNEMENT);



    private final String nom;
    private final double prix;
    private final String description;
    private final Categorie categorie;


    Accompagnements(String nom, String description ,double prix, Categorie categorie) {
        this.nom = nom;
        this.prix = prix;
        this.categorie = categorie;
        this.description = description;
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



