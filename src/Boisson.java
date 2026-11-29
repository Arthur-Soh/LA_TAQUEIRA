import java.util.*;

public enum Boisson implements Article {

    COCA33("CocaCola 33CL",3.00),
    COCA50("CocaCola 50CL",4.00),
    COCA75("CocaCola 75CL",6.00),
    ORANGINA33("ORANGINA 33CL",3.00),
    ORANGINA50("ORANGINA 50CL",4.00),
    ORANGINA75("ORANGINA 75CL",6.00),
    Desperado33("Desperado 33CL",5.00),
    Desperado50("Desperado 50CL",10.00),
    Desperado75("Desperado 75CL",15.00);

    private final String nom ;
    private final double Prix ;

    Boisson(String nom ,double Prix)
    {
        this.nom=nom;
        this.Prix = Prix ;
    }

    @Override
    public String getNom()
    {
        return nom ;
    }

    @Override
    public double getPrix()
    {
        return Prix ;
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
        return this ;
    }



}
