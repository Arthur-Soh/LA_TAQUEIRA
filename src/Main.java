import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Carte carte = new Carte(new ArrayList<>());

        // Ingrédients que le client peut ajouter en supplément (les mêmes pour tous les tacos)
        ArrayList<Ingredient> supplements = new ArrayList<>();
        supplements.add(Ingredient.Guacamole);
        supplements.add(Ingredient.Sauce);
        supplements.add(Ingredient.Piment);
        supplements.add(Ingredient.Citron);
        supplements.add(Ingredient.Nachos);
        supplements.add(Ingredient.Fromage);
        supplements.add(Ingredient.Banane_Frites);

        // Plat 1 : Tacos Poulet (sa propre recette)
        ArrayList<IngredientsInfo> recettePoulet = new ArrayList<>();
        recettePoulet.add(new IngredientsInfo(Ingredient.POULET, 1));
        recettePoulet.add(new IngredientsInfo(Ingredient.Fromage, 1));
        recettePoulet.add(new IngredientsInfo(Ingredient.OIGNON, 1));
        recettePoulet.add(new IngredientsInfo(Ingredient.TOMATE, 1));
        recettePoulet.add(new IngredientsInfo(Ingredient.Sauce, 1));

        // Plat 2 : Tacos Boeuf
        ArrayList<IngredientsInfo> recetteBoeuf = new ArrayList<>();
        recetteBoeuf.add(new IngredientsInfo(Ingredient.BOEUF, 1));
        recetteBoeuf.add(new IngredientsInfo(Ingredient.Fromage, 1));
        recetteBoeuf.add(new IngredientsInfo(Ingredient.OIGNON, 1));
        recetteBoeuf.add(new IngredientsInfo(Ingredient.Persil, 1));
        recetteBoeuf.add(new IngredientsInfo(Ingredient.Sauce, 1));

        // Plat 3 : Tacos TAQUEIRA (poulet et boeuf)
        ArrayList<IngredientsInfo> recetteTaqueira = new ArrayList<>();
        recetteTaqueira.add(new IngredientsInfo(Ingredient.POULET, 1));
        recetteTaqueira.add(new IngredientsInfo(Ingredient.BOEUF, 1));
        recetteTaqueira.add(new IngredientsInfo(Ingredient.Fromage, 2));
        recetteTaqueira.add(new IngredientsInfo(Ingredient.Sauce, 1));

        carte.ajouter(new Plat("Tacos Poulet", "Tacos au poulet", 8.50, recettePoulet, supplements));
        carte.ajouter(new Plat("Tacos Boeuf", "Tacos au boeuf", 9.00, recetteBoeuf, supplements));
        carte.ajouter(new Plat("Tacos TAQUEIRA", "Tacos maison poulet et boeuf", 10.00, recetteTaqueira, supplements));

        // Accompagnements, desserts, boissons : déjà définis dans leurs enums, on les ajoute tels quels
        for (Accompagnements a : Accompagnements.values()) {
            carte.ajouter(a);
        }
        for (Desserts d : Desserts.values()) {
            carte.ajouter(d);
        }
        for (Boisson b : Boisson.values()) {
            carte.ajouter(b);
        }

        // Menus : les choix autorisés viennent de la carte (à faire APRES avoir rempli la carte)
        List<Article> boissonsMoyennes = new ArrayList<>();
        List<Article> boissonsGrandes = new ArrayList<>();
        for (Boisson b : Boisson.values()) {
            if (b.getTaille() == Taille.Moyen) {
                boissonsMoyennes.add(b);
            }
            if (b.getTaille() == Taille.Grand) {
                boissonsGrandes.add(b);
            }
        }


        List<ChoixMenu> choixClassic = new ArrayList<>();
        choixClassic.add(new ChoixMenu(Categorie.PLAT, carte.getParCategorie(Categorie.PLAT)));
        choixClassic.add(new ChoixMenu(Categorie.ACCOMPAGNEMENT, carte.getParCategorie(Categorie.ACCOMPAGNEMENT)));
        choixClassic.add(new ChoixMenu(Categorie.BOISSON, boissonsMoyennes));
        carte.ajouter(new Menu("Menu Classic", 12.90, choixClassic));

        List<ChoixMenu> choixMaxi = new ArrayList<>();
        choixMaxi.add(new ChoixMenu(Categorie.PLAT, carte.getParCategorie(Categorie.PLAT)));
        choixMaxi.add(new ChoixMenu(Categorie.ACCOMPAGNEMENT, carte.getParCategorie(Categorie.ACCOMPAGNEMENT)));
        choixMaxi.add(new ChoixMenu(Categorie.BOISSON, boissonsGrandes));
        choixMaxi.add(new ChoixMenu(Categorie.DESSERT, carte.getParCategorie(Categorie.DESSERT)));
        carte.ajouter(new Menu("Menu Maxi", 16.90, choixMaxi));

        // On lance le menu
        Restaurant restaurant = new Restaurant("La Taqueira", carte);
        ConsoleApp console = new ConsoleApp(restaurant);
        console.menuPrincipal();
    }
}