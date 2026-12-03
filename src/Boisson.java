import java.util.*;

public enum Boisson implements Article {

    COCA33("CocaCola 33CL",3.00,Taille.Petit),
    COCA50("CocaCola 50CL",4.00,Taille.Moyen),
    COCA75("CocaCola 75CL",6.00,Taille.Grand),
    ORANGINA33("ORANGINA 33CL",3.00,Taille.Petit),
    ORANGINA50("ORANGINA 50CL",6.00,Taille.Moyen),
    ORANGINA75("ORANGINA 75CL",6.00,Taille.Grand),
    Desperado33("Desperado 33CL",5.00,Taille.Petit),
    Desperado50("Desperado 50CL",10.00,Taille.Moyen),
    Desperado75("Desperado 75CL",15.00,Taille.Grand);

    private final String nom ;
    private final double prix ;
   private final Taille taille ;

    Boisson(String nom ,double Prix,Taille taille)
    {
        this.nom=nom;
        this.prix = Prix ;
        this.taille = taille ;
    }

    public Taille getTaille()
    {
        return taille ;
    }

    @Override
    public String getNom()
    {
        return nom ;
    }

    @Override
    public double getPrix()
    {
        return prix ;
    }

    @Override
    public List<String> getDetails()
    {
        return List.of() ;
    }

    @Override
    public Categorie getCategorie()
    {
        return Categorie.BOISSON ;
    }

    @Override
    public Article copier(){
        return this;
    }



}
