//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
public class main{
public static void main(String[] args) {
        Carte carte = new Carte(new ArrayList<>());
        Restaurant restaurant = new Restaurant("La Taqueira", carte);
        ConsoleApp console = new ConsoleApp(restaurant);
        console.menuPrincipal();
    }
}
}
