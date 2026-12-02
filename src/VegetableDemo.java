import java.util.ArrayList;

public class VegetableDemo {
    public static void main(String[] args) {
        ArrayList<Vegetable> vegetables = new ArrayList<>();
        ArrayList<Tomato> tomatoes = new ArrayList<>();
        ArrayList<Pepper> peppers = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            vegetables.add(new Vegetable(
                    "Vegetable " + i,
                    "Green",
                    "Romania",
                    1.0 + i,
                    true,
                    5.0 + i
            ));
        }

        for (int i = 1; i <= 10; i++) {
            tomatoes.add(new Tomato(
                    "Tomato " + i,
                    "Red",
                    "Romania",
                    0.5 + i,
                    true,
                    8.0 + i,
                    "Cherry",
                    94,
                    true
            ));
        }

        for (int i = 1; i <= 10; i++) {
            peppers.add(new Pepper(
                    "Pepper " + i,
                    "Green",
                    "Romania",
                    0.3 + i,
                    true,
                    7.0 + i,
                    "Bell Pepper",
                    30,
                    false
            ));
        }


        System.out.println("Vegetables");
        for (Vegetable v : vegetables) {
//            System.out.println(v);
            v.printDetails();
            System.out.println("\n \n");
        }


        System.out.println("\nTomatoes");
        for (Tomato t : tomatoes) {
//            System.out.println(t);
            t.printDetails();
            System.out.println("\n \n");
        }


        System.out.println("\nPeppers");
        for (Pepper p : peppers) {
//            System.out.println(p);
            p.printDetails();
            System.out.println("\n \n");
        }
    }
}
