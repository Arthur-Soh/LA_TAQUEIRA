public enum Ingredient {


    POULET("Poulet",6.00),
    BOEUF("Boeuf",6.00),
    SOJA("Galette Soja", 6.00),
    OIGNON("Oignon",0.00) ,
    TOMATE ("Tomate",0.00),
    Persil ("Persil",0.00),
    Guacamole("Guacamole",0.00) ,
    Sauce("Sauce_Taqé",0.00),
    Piment("Piment",0.00),
    Citron("Citron",0.00),
    Nachos ("Nachos",0.00),
    Banane_Frites("Banane_Frites",0.00) ,
    Fromage("Fromage",0.00);

    private final String nom ;
    private final double prixSupp ;

    Ingredient(String nom , double prixSupp)
    {
        this.nom = nom ;
        this.prixSupp = prixSupp ;

    }

    public String getNom() {
        return nom;
    }

    public double getprixSupp() {
        return prixSupp;
    }
}
