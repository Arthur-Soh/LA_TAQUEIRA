import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Carte carte = new Carte(new ArrayList<>());
                
        
        carte.ajouter(new Plat("Tacos Poulet", "Tacos au poulet et sauce fromagere", 8.50, new ArrayList<>(), new ArrayList<>()));
        carte.ajouter(new Plat("Tacos Boeuf", "Tacos au boeuf hache", 9.00, new ArrayList<>(), new ArrayList<>()));
        carte.ajouter(new Plat("Tacos TAQUEIRA", "Tacos poulet et boeuf", 10.00, new ArrayList<>(), new ArrayList<>()));
        carte.ajouter(new ProduitSimple("Frites", "Frites maison", 2.50, Categorie.ACCOMPAGNEMENT));
        carte.ajouter(new ProduitSimple("Potatoes", "Potatoes epicees", 3.00, Categorie.ACCOMPAGNEMENT));
        carte.ajouter(new ProduitSimple("Brownie", "Brownie au chocolat", 2.80, Categorie.DESSERT));
        carte.ajouter(new ProduitSimple("Cookie", "Cookie maison", 2.00, Categorie.DESSERT));

        Restaurant restaurant = new Restaurant("La Taqueira", carte);
        ConsoleApp console = new ConsoleApp(restaurant);
        console.menuPrincipal();
    }
}