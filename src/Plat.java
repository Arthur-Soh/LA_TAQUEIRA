import java.util.*;

public class Plat extends ProduitCuisine {

    private final double prixBase;
    private final List<IngredientsInfo> composition;   // recette d'origine
    private final List<Ingredient> supplements;        // ingrédients proposés en supplément
    private final Map<Ingredient, Integer> ajouts = new EnumMap<>(Ingredient.class);
    private final Map<Ingredient, Integer> retraits = new EnumMap<>(Ingredient.class);
    private final List<String> detailsModifications = new ArrayList<>();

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
        if ((ingredient == Ingredient.POULET || ingredient == Ingredient.BOEUF)
                && quantiteBase(ingredient) > 0) {
            throw new IllegalArgumentException(
                    "L'ingrédient principal " + ingredient.getNom() + " ne peut pas être retiré.");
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

    private int quantiteBase(Ingredient ingredient) {
        int total = 0;

        for (IngredientsInfo ligne : composition) {
            if (ligne.getIngredient() == ingredient) {
                total += ligne.getQuantite();
            }
        }

        return total;
    }

    public int quantiteActuelle(Ingredient ingredient) {
        return quantiteBase(ingredient)
                + ajouts.getOrDefault(ingredient, 0)
                - retraits.getOrDefault(ingredient, 0);
    }

    public double getPrixBase() {
        return prixBase;
    }

    @Override
    public double getPrix() {
        return prixBase + getSupplements();
    }

    // Les prix des suppléments sont multipliés par la quantité commandée.
    public List<String> getDetails(int multiplicateur) {

        List<String> details = new ArrayList<>();

        // Composition d'origine : elle reste visible même si le client
        // a demandé de retirer certains ingrédients.
        details.add("Composition initiale :");

        for (IngredientsInfo ligne : composition) {
            details.add(
                    "    " + ligne.getQuantite() + " x "
                            + ligne.getIngredient().getNom()
            );
        }

        // Les ajouts et les retraits sont affichés séparément.
        if (!ajouts.isEmpty() || !retraits.isEmpty()) {
            details.add("SUPPLÉMENTS / MODIFICATIONS :");

            for (Map.Entry<Ingredient, Integer> ajout : ajouts.entrySet()) {
                double prix = ajout.getKey().getprixSupp() * ajout.getValue() * multiplicateur;
                details.add(
                        "    + " + ajout.getValue() + " x "
                                + ajout.getKey().getNom()
                                + "\t"
                                + String.format(Locale.FRANCE, "%.2f €", prix)
                );
            }

            for (Map.Entry<Ingredient, Integer> retrait : retraits.entrySet()) {
                details.add(
                        "    - " + retrait.getValue() + " x "
                                + retrait.getKey().getNom()
                );
            }
        }

        return details;
    }

    @Override
    public Plat copier() {
        Plat copie = new Plat(nom, description, prixBase, composition, supplements);
        copie.ajouts.putAll(ajouts);
        copie.retraits.putAll(retraits);
        return copie;
    }
}