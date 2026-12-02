import java.util.*;

public class Plat extends ProduitCuisine {

    private final double prixBase;
    private final List<IngredientsInfo> composition;   // recette d'origine
    private final List<Ingredient> supplements;        // ingrédients proposés en supplément
    private final Map<Ingredient, Integer> ajouts = new EnumMap<>(Ingredient.class);
    private final Map<Ingredient, Integer> retraits = new EnumMap<>(Ingredient.class);

    public Plat(String nom, String description, double prixBase,
                List<IngredientsInfo> composition, List<Ingredient> supplements) {
        super(nom, description, Categorie.PLAT);
        this.prixBase = prixBase;

        // On recopie la composition pour ne pas partager avec un autre plat
        this.composition = new ArrayList<>();
        for (IngredientsInfo l : composition) {
            this.composition.add(new IngredientsInfo(l.getIngredient(), l.getQuantite()));
        }

        this.supplements = new ArrayList<>(supplements);
    }

    public void ajouterSupp(Ingredient ingredient, int qte)
            {
        if (qte <= 0) {
            throw new IllegalArgumentException("La quantité doit être positive.");
        }
        if (!supplements.contains(ingredient)) {throw new IllegalArgumentException( ingredient.getNom() + " n'est pas proposé en supplément pour " + nom + ".");
        }
        int dejaAjoute = ajouts.getOrDefault(ingredient, 0);
        ajouts.put(ingredient, dejaAjoute + qte);
    }

    public void retirer(Ingredient ingredient, int qte) {
        if (qte <= 0) {throw new IllegalArgumentException("La quantité doit être positive.");
        }
        int dispo = quantiteActuelle(ingredient);
        if (qte > dispo) {throw new IllegalArgumentException("Impossible de retirer " + qte + " " + ingredient.getNom() + " : il n'y en a que " + dispo);
        }

        // On annule d'abord les portions ajoutées en supplément
        int dansAjouts = Math.min(qte, ajouts.getOrDefault(ingredient, 0));
        if (dansAjouts > 0)
        {
            int reste = ajouts.get(ingredient) - dansAjouts;
            if (reste == 0)
            {
                ajouts.remove(ingredient);
            } else
            {
                ajouts.put(ingredient, reste);
            }
        }

        // Puis on retire le reste de la recette d'origine
        int aRetirer = qte - dansAjouts;
        if (aRetirer > 0)
        {
            int dejaRetire = retraits.getOrDefault(ingredient, 0);
            retraits.put(ingredient, dejaRetire + aRetirer);
        }
    }



    public double getSupplements() {
        double total = 0;
        for (Map.Entry<Ingredient, Integer> e : ajouts.entrySet())
        {
            total += e.getKey().getprixSupp() * e.getValue();   // e.getKey() = l'ingrédient
        }
        return total;
    }

    private int quantiteBase(Ingredient ingredient)
    {
        int total = 0;

        for (IngredientsInfo ligne : composition) {
            if (ligne.getIngredient() == ingredient) {
                total += ligne.getQuantite();
            }
        }

        return total;
    }

    public int quantiteActuelle(Ingredient ingredient)
    {
        return quantiteBase(ingredient)
                + ajouts.getOrDefault(ingredient, 0)
                - retraits.getOrDefault(ingredient, 0);
    }

    @Override
    public double getPrix() {
        return prixBase + getSupplements();
    }

    @Override
    public List<String> getDetails() {

        List<String> detailsModifications = new ArrayList<>();

        // Afficher les ingrédients ajoutés en supplément
        for (Map.Entry<Ingredient, Integer> ajout : ajouts.entrySet()) {

            Ingredient ingredientAjoute = ajout.getKey();
            int quantiteAjoutee = ajout.getValue();

            double prixTotalSupplement =
                    ingredientAjoute.getprixSupp() * quantiteAjoutee;

            detailsModifications.add(
                    String.format("+ %d %s %.2f €",
                            quantiteAjoutee,
                            ingredientAjoute.getNom(),
                            prixTotalSupplement)
            );
        }

        // Afficher les ingrédients retirés de la recette
        for (Map.Entry<Ingredient, Integer> retrait : retraits.entrySet()) {

            Ingredient ingredientRetire = retrait.getKey();
            int quantiteRetiree = retrait.getValue();

            detailsModifications.add(
                    "- " + quantiteRetiree + " " + ingredientRetire.getNom()
            );
        }

        return detailsModifications;
    }

    @Override
    public Plat copier() {
        Plat copie = new Plat(nom, description, prixBase, composition, supplements);
        copie.ajouts.putAll(ajouts);
        copie.retraits.putAll(retraits);
        return copie;
    }
}