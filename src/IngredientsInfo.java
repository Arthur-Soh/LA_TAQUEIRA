public class IngredientsInfo {

    private final Ingredient ingredient;
    private int quantite;

    public IngredientsInfo(Ingredient ingredient, int quantite) {
        if (ingredient == null) {
            throw new IllegalArgumentException(
                    "L'ingrédient ne peut pas être null."
            );
        }
        if (quantite <= 0) {
            throw new IllegalArgumentException(
                    "La quantité doit être positive."
            );
        }
        this.ingredient = ingredient;
        this.quantite = quantite;
    }
    public Ingredient getIngredient()
    {
        return ingredient;
    }

    public void setQuantite(int nouvelleQuantite)
    {
        if (nouvelleQuantite <= 0) {
            throw new IllegalArgumentException(
                    "La quantité doit être positive."
            );
        }

        this.quantite = nouvelleQuantite;
    }
    public int getQuantite() {
        return quantite;
    }


}
