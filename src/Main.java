import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Carte carte = new Carte(new ArrayList<>());

        // Liste des ingrédients des tacos . 
        ArrayList<IngredientsInfo> recette = new ArrayList<>();
        recette.add(new IngredientsInfo(Ingredient.POULET, 1));
        recette.add(new IngredientsInfo(Ingredient.Fromage, 1));
        recette.add(new IngredientsInfo(Ingredient.OIGNON, 1));
        recette.add(new IngredientsInfo(Ingredient.TOMATE, 1));
        recette.add(new IngredientsInfo(Ingredient.Sauce, 1));

        // Ingrédients à rajouter ou pas 
        ArrayList<Ingredient> supplements = new ArrayList<>();
        supplements.add(Ingredient.POULET);
        supplements.add(Ingredient.OIGNON);
        supplements.add(Ingredient.TOMATE);
        supplements.add(Ingredient.Persil);
        supplements.add(Ingredient.Guacamole);
        supplements.add(Ingredient.Sauce);
        supplements.add(Ingredient.Piment);
        supplements.add(Ingredient.Citron);
        supplements.add(Ingredient.Nachos);
        supplements.add(Ingredient.Banane_Frites);
        supplements.add(Ingredient.Fromage);

        // Plats
        carte.ajouter(new Plat("Tacos Poulet", "Tacos au poulet", 8.50, recette, supplements));
        carte.ajouter(new Plat("Tacos Boeuf", "Tacos au boeuf", 9.00, recette, supplements));
        carte.ajouter(new Plat("Tacos TAQUEIRA", "Tacos maison", 10.00, recette, supplements));

        // Accompagnements
        carte.ajouter(new ProduitSimple("Frites", "Frites maison", 2.50, Categorie.ACCOMPAGNEMENT));
        carte.ajouter(new ProduitSimple("Potatoes", "Potatoes epicees", 3.00, Categorie.ACCOMPAGNEMENT));

        // Desserts
        carte.ajouter(new ProduitSimple("Churros", "Churros sucres", 3.50, Categorie.DESSERT));
        carte.ajouter(new ProduitSimple("Flan", "Flan maison", 3.00, Categorie.DESSERT));
        carte.ajouter(new ProduitSimple("Torta de cielo", "Gateau mexicain", 3.80, Categorie.DESSERT));

        //  BOissons 
        carte.ajouter(new ProduitSimple("CocaCola 33CL", "Coca petit", 3.00, Categorie.BOISSON));
        carte.ajouter(new ProduitSimple("CocaCola 50CL", "Coca moyen", 4.00, Categorie.BOISSON));
        carte.ajouter(new ProduitSimple("CocaCola 75CL", "Coca grand", 6.00, Categorie.BOISSON));
        carte.ajouter(new ProduitSimple("Orangina 33CL", "Orangina petit", 3.00, Categorie.BOISSON));
        carte.ajouter(new ProduitSimple("Orangina 50CL", "Orangina moyen", 4.00, Categorie.BOISSON));
        carte.ajouter(new ProduitSimple("Orangina 75CL", "Orangina grand", 6.00, Categorie.BOISSON));
        carte.ajouter(new ProduitSimple("Jarritos 33CL", "Soda mexicain petit", 3.50, Categorie.BOISSON));
        carte.ajouter(new ProduitSimple("Jarritos 50CL", "Soda mexicain moyen", 4.50, Categorie.BOISSON));
        carte.ajouter(new ProduitSimple("Jarritos 75CL", "Soda mexicain grand", 6.50, Categorie.BOISSON));

        // On lance le menu
        Restaurant restaurant = new Restaurant("La Taqueira", carte);
        ConsoleApp console = new ConsoleApp(restaurant);
        console.menuPrincipal();
    }
}