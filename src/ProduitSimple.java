public class ProduitSimple extends ProduitCuisine {

    private final double prix;

    public ProduitSimple(String nom, String description, double prix, Categorie categorie)
    {
        super(nom, description, categorie);
        this.prix = prix;
    }

    @Override
    public double getPrix()
    {
        return prix;
    }

    @Override
    public ProduitSimple copier()
    {
        return new ProduitSimple(nom, description, prix, categorie);
    }
}
