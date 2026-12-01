public class IngredientsInfo {

    private final Ingredient ingredient;
    private int quantite;

    public IngredientsInfo(Ingredient ingredient, int quantite) {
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
