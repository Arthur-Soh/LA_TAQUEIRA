import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Carte carte = new Carte(new ArrayList<>());

        // Composition du tacos poulet
        Plat tacosPoulet = new Plat(
                "Tacos Poulet",
                "Tacos au poulet et sauce fromagere",
                8.50,

                List.of(
                        new IngredientsInfo(Ingredient.POULET, 1),
                        new IngredientsInfo(Ingredient.Fromage, 1),
                        new IngredientsInfo(Ingredient.Sauce, 1),
                        new IngredientsInfo(Ingredient.OIGNON, 1)
                ),

                List.of(
                        Ingredient.BOEUF,
                        Ingredient.POULET,
                        Ingredient.Guacamole,
                        Ingredient.Nachos,
                        Ingredient.Piment
                )
        );

        // Composition du tacos boeuf
        Plat tacosBoeuf = new Plat(
                "Tacos Boeuf",
                "Tacos au boeuf hache",
                9.00,

                List.of(
                        new IngredientsInfo(Ingredient.BOEUF, 1),
                        new IngredientsInfo(Ingredient.Fromage, 1),
                        new IngredientsInfo(Ingredient.Sauce, 1),
                        new IngredientsInfo(Ingredient.TOMATE, 1)
                ),

                List.of(
                        Ingredient.POULET,
                        Ingredient.BOEUF,
                        Ingredient.Guacamole,
                        Ingredient.Nachos,
                        Ingredient.Piment
                )
        );

        // Composition du tacos Taqueira
        Plat tacosVégé = new Plat(
                "Tacos Végé",
                "Tacos végétarien",
                10.00,

                List.of(
                        new IngredientsInfo(Ingredient.TOMATE, 1),
                        new IngredientsInfo(Ingredient.Persil, 1),
                        new IngredientsInfo(Ingredient.Fromage, 1),
                        new IngredientsInfo(Ingredient.Sauce, 1),
                        new IngredientsInfo(Ingredient.OIGNON, 1)
                ),

                List.of(
                        Ingredient.POULET,
                        Ingredient.BOEUF,
                        Ingredient.Guacamole,
                        Ingredient.Nachos,
                        Ingredient.Piment
                )
        );

        carte.ajouter(tacosPoulet);
        carte.ajouter(tacosBoeuf);
        carte.ajouter(tacosVégé);

        carte.ajouter(new ProduitSimple(
                "Frites", "Frites maison", 2.50, Categorie.ACCOMPAGNEMENT
        ));

        carte.ajouter(new ProduitSimple(
                "Banana", "Bananes Frites", 3.00, Categorie.ACCOMPAGNEMENT
        ));

        carte.ajouter(new ProduitSimple(
                "Brownie", "Brownie au chocolat", 2.80, Categorie.DESSERT
        ));

        carte.ajouter(new ProduitSimple(
                "Cookie", "Cookie maison", 2.00, Categorie.DESSERT
        ));

        Restaurant restaurant = new Restaurant("La Taqueira", carte);

        ConsoleApp console = new ConsoleApp(restaurant);

        console.menuPrincipal();
    }
}