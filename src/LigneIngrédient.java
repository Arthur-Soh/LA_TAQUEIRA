public class LigneIngrédient {

    private final Ingredient ingredient;
    private int quantite;

    public LigneIngrédient(Ingredient ingredient, int quantite)
    {
        this.ingredient = ingredient;
        this.quantite = quantite;


    }

    public Ingredient getIngredient()
    {
        return ingredient;
    }

    public int getQuantite()
    {
        return quantite;
    }

    public void setQuantite(int quantite)
    {
        this.quantite = quantite;
    }
}