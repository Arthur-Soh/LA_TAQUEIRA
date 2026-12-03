import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Carte carte = new Carte(new ArrayList<>());

        // Ingrédients que le client peut ajouter en supplément
        ArrayList<Ingredient> supplementsPoulet = new ArrayList<>();
        supplementsPoulet.add(Ingredient.POULET);
        supplementsPoulet.add(Ingredient.Guacamole);
        supplementsPoulet.add(Ingredient.Sauce);
        supplementsPoulet.add(Ingredient.Persil);
        supplementsPoulet.add(Ingredient.TOMATE);
        supplementsPoulet.add(Ingredient.OIGNON);
        supplementsPoulet.add(Ingredient.Piment);
        supplementsPoulet.add(Ingredient.Citron);
        supplementsPoulet.add(Ingredient.Nachos);
        supplementsPoulet.add(Ingredient.Fromage);
        supplementsPoulet.add(Ingredient.Banane_Frites);

        ArrayList<Ingredient> supplementsVege = new ArrayList<>();
        supplementsPoulet.add(Ingredient.SOJA);
        supplementsPoulet.add(Ingredient.Guacamole);
        supplementsPoulet.add(Ingredient.Sauce);
        supplementsPoulet.add(Ingredient.Persil);
        supplementsPoulet.add(Ingredient.TOMATE);
        supplementsPoulet.add(Ingredient.OIGNON);
        supplementsPoulet.add(Ingredient.Piment);
        supplementsPoulet.add(Ingredient.Citron);
        supplementsPoulet.add(Ingredient.Nachos);
        supplementsPoulet.add(Ingredient.Fromage);
        supplementsPoulet.add(Ingredient.Banane_Frites);

        ArrayList<Ingredient> supplementsBoeuf = new ArrayList<>();
        supplementsBoeuf.add(Ingredient.BOEUF);
        supplementsBoeuf.add(Ingredient.Guacamole);
        supplementsBoeuf.add(Ingredient.Sauce);
        supplementsBoeuf.add(Ingredient.TOMATE);
        supplementsBoeuf.add(Ingredient.OIGNON);
        supplementsBoeuf.add(Ingredient.Piment);
        supplementsBoeuf.add(Ingredient.Piment);
        supplementsBoeuf.add(Ingredient.Citron);
        supplementsBoeuf.add(Ingredient.Nachos);
        supplementsBoeuf.add(Ingredient.Fromage);
        supplementsBoeuf.add(Ingredient.Banane_Frites);

        ArrayList<Ingredient> supplementsTaqueira = new ArrayList<>();
        supplementsTaqueira.add(Ingredient.POULET);
        supplementsTaqueira.add(Ingredient.BOEUF);
        supplementsTaqueira.add(Ingredient.Guacamole);
        supplementsTaqueira.add(Ingredient.Sauce);
        supplementsTaqueira.add(Ingredient.TOMATE);
        supplementsTaqueira.add(Ingredient.OIGNON);
        supplementsTaqueira.add(Ingredient.Piment);
        supplementsTaqueira.add(Ingredient.Piment);
        supplementsTaqueira.add(Ingredient.Citron);
        supplementsTaqueira.add(Ingredient.Nachos);
        supplementsTaqueira.add(Ingredient.Fromage);
        supplementsTaqueira.add(Ingredient.Banane_Frites);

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

        // Plat 4 : Tacos Vegetarien (sa propre recette)
        ArrayList<IngredientsInfo> recetteVege = new ArrayList<>();
        recettePoulet.add(new IngredientsInfo(Ingredient.SOJA, 1));
        recettePoulet.add(new IngredientsInfo(Ingredient.Persil, 1));
        recettePoulet.add(new IngredientsInfo(Ingredient.OIGNON, 1));
        recettePoulet.add(new IngredientsInfo(Ingredient.TOMATE, 1));
        recettePoulet.add(new IngredientsInfo(Ingredient.Sauce, 1));

        carte.ajouter(new Plat("Pollo Taco", "Taco au poulet", 8.50, recettePoulet, supplementsPoulet));
        carte.ajouter(new Plat("Biria Taco", "Tacos au boeuf", 9.00, recetteBoeuf, supplementsBoeuf));
        carte.ajouter(new Plat("'TAQUEIRA' Taco ", "Taco maison poulet et boeuf", 10.00, recetteTaqueira, supplementsTaqueira));
        carte.ajouter(new Plat("Vege Taco", "Taco vegetarien", 8.50, recetteVege, supplementsPoulet));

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