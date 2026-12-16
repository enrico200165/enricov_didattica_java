package calcio;


public class Calcio {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Calciatore g11 = new Calciatore("Perin", "portiere", 36, "Juve");
        Calciatore g12 = new Calciatore("Chiesa", "attaccante", 7, "Juve");
        Calciatore g21 = new Calciatore("Milinkovic-Savic", "portiere", 32, "Toro");
        Calciatore g22 = new Calciatore("Zapata", "attaccante", 91, "Toro");
        
        Goal goal1 = new Goal(20, false, g12);
        Goal goal2 = new Goal(40, false, g12);
        Goal goal3 = new Goal(64, false, g22);
        Goal cart[] = {goal1, goal2, goal3};
        Partita p1 = new Partita("Juve", "Toro", "Rizzoli", cart);

        System.out.println(p1);
        System.out.println(p1.vincitrice());
        
        System.out.println("______________________________________________________");

        Goal emptycart[] = {};
        Partita p2 = new Partita("Toro", "Juve", "Valeri", emptycart);

        System.out.println(p2);
        System.out.println(p2.vincitrice());

    }
    
}
