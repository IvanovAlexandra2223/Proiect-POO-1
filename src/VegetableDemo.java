import javax.swing.*;
import java.util.ArrayList;
import java.util.Scanner;

public class VegetableDemo {
    public static void main(String[] args) {
        ArrayList<Vegetable> vegetables = new ArrayList<>();
        ArrayList<Tomato> tomatoes = new ArrayList<>();
        ArrayList<Pepper> peppers = new ArrayList<>();
        ArrayList<Vegetable> allVegetables = new ArrayList<>();

        vegetables.add(new Vegetable("Carrot", "Orange", "Romania", 0.15, true, 4.50));
        vegetables.add(new Vegetable("Cucumber", "Green", "Romania", 0.30, true, 5.00));
        vegetables.add(new Vegetable("Broccoli", "Green", "Italy", 0.40, true, 12.00));
        vegetables.add(new Vegetable("Zucchini", "Green", "Spain", 0.35, true, 7.50));
        vegetables.add(new Vegetable("Eggplant", "Purple", "Turkey", 0.45, true, 8.00));
        vegetables.add(new Vegetable("Potato", "Brown", "Romania", 0.25, true, 3.50));
        vegetables.add(new Vegetable("Red Onion", "Red", "Romania", 0.12, true, 6.00));
        vegetables.add(new Vegetable("Cabbage", "Green", "Poland", 1.20, true, 4.00));
        vegetables.add(new Vegetable("Lettuce", "Green", "Netherlands", 0.30, false, 5.50));
        vegetables.add(new Vegetable("Cauliflower", "White", "Romania", 0.80, true, 9.00));

        tomatoes.add(new Tomato("Cherry Tomato", "Red", "Romania", 0.15, true, 14.00, "Cherry", 94, true));
        tomatoes.add(new Tomato("Roma Tomato", "Red", "Italy", 0.18, true, 9.50, "Roma", 93, true));
        tomatoes.add(new Tomato("Beefsteak Tomato", "Red", "Netherlands", 0.35, true, 12.00, "Beefsteak", 95, true));
        tomatoes.add(new Tomato("Green Tomato", "Green", "Romania", 0.20, true, 7.00, "Greenhouse", 94, false));
        tomatoes.add(new Tomato("Yellow Tomato", "Yellow", "Spain", 0.22, true, 13.00, "Golden", 95, true));
        tomatoes.add(new Tomato("Black Krim", "Dark Red", "Italy", 0.30, true, 18.00, "Heirloom", 94, true));
        tomatoes.add(new Tomato("Plum Tomato", "Red", "Turkey", 0.16, true, 8.50, "Plum", 92, true));
        tomatoes.add(new Tomato("Pink Tomato", "Pink", "Romania", 0.28, true, 11.00, "Pink Brandywine", 95, true));
        tomatoes.add(new Tomato("Orange Tomato", "Orange", "Spain", 0.24, true, 13.50, "Orange Sun", 94, true));
        tomatoes.add(new Tomato("Unripe Tomato", "Light Green", "Romania", 0.19, false, 6.50, "Greenhouse", 93, false));

        peppers.add(new Pepper("Red Bell Pepper", "Red", "Romania", 0.20, true, 9.00, "Bell Pepper", 120, false));
        peppers.add(new Pepper("Green Bell Pepper", "Green", "Romania", 0.18, true, 7.00, "Bell Pepper", 110, false));
        peppers.add(new Pepper("Yellow Bell Pepper", "Yellow", "Spain", 0.22, true, 10.00, "Bell Pepper", 130, false));
        peppers.add(new Pepper("Orange Bell Pepper", "Orange", "Netherlands", 0.21, true, 11.00, "Bell Pepper", 125, false));
        peppers.add(new Pepper("Jalapeno", "Green", "Mexico", 0.035, true, 35.00, "Jalapeno", 45, true));
        peppers.add(new Pepper("Habanero", "Orange", "Mexico", 0.025, true, 55.00, "Habanero", 50, true));
        peppers.add(new Pepper("Cayenne Pepper", "Red", "Turkey", 0.04, true, 28.00, "Cayenne", 40, true));
        peppers.add(new Pepper("Banana Pepper", "Yellow", "Italy", 0.06, true, 18.00, "Banana Pepper", 60, false));
        peppers.add(new Pepper("Poblano Pepper", "Dark Green", "Mexico", 0.15, true, 24.00, "Poblano", 80, false));
        peppers.add(new Pepper("Chili Pepper", "Red", "Romania", 0.02, false, 30.00, "Chili", 35, true));

        allVegetables.addAll(vegetables);
        allVegetables.addAll(tomatoes);
        allVegetables.addAll(peppers);


//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("\nSearching by color and origin:");
//        System.out.print("Enter color: ");
//        String color = scanner.nextLine();
//        System.out.print("Enter country of origin: ");
//        String origin = scanner.nextLine();
//        searchByColorAndOrigin(allVegetables, color, origin);
//
//
//        System.out.println("\nSearching by weight and price:");
//        System.out.print("Enter minimum weight: ");
//        double minWeight = scanner.nextDouble();
//        System.out.print("Enter maximum price: ");
//        double maxPrice = scanner.nextDouble();
//        searchByWeightAndPrice(allVegetables, minWeight, maxPrice);
//
//        scanner.close();


        SwingUtilities.invokeLater(() -> {
            VegetableGUI gui = new VegetableGUI(vegetables, tomatoes, peppers);
            gui.setVisible(true);
        });
    }
}
