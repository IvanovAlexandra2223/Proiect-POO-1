public class App {
    public static void main(String[] args) throws Exception {
        


        Product p0 = new Product();
        FoodProduct p1 = new FoodProduct();
        NonFoodProduct p2 = new NonFoodProduct();

        p0.printDetails();
        p1.printDetails();
        p2.printDetails();



        //WEEK 2
        PhysicalProduct f1 = new PhysicalProduct();
        PhysicalProduct f2 = new PhysicalProduct("Laptop", 3200.0, "argintiu", "aluminiu", 1.8, 24, 12);
        PhysicalProduct f3 = new PhysicalProduct(f2);

        DigitalProduct d1 = new DigitalProduct();
        DigitalProduct d2 = new DigitalProduct("Photoshop", 350.0, "Windows", "Engleza", "EXE", 3200.5, "PS-1045-1982");
        DigitalProduct d3 = new DigitalProduct(d2);


        //WEEK 3

        Object[] vFP = {
            new FoodProduct("Apple", 1.50, "15.12.2026", 52, 0.18, 10.4, 4),
            new FoodProduct("Banana", 2.00, "10.12.2026", 89, 0.12, 12.2, 5),
            new FoodProduct("Milk", 3.50, "05.12.2026", 61, 1.03, 5.0, 4),
            new FoodProduct("Chocolate", 5.00, "20.06.2027", 546, 0.10, 59.4, 20),
            new FoodProduct("Bread", 4.00, "08.12.2026", 265, 0.50, 5.0, 20),
            new FoodProduct("Yogurt", 2.50, "12.12.2026", 59, 0.15, 3.2, 4),
            new FoodProduct("Orange Juice", 6.00, "07.12.2026", 45, 1.00, 8.4, 4),
            new FoodProduct("Cheese", 8.50, "15.01.2027", 402, 0.25, 1.3, 4),
            new FoodProduct("Strawberries", 7.00, "06.12.2026", 32, 0.30, 4.9, 4),
            new FoodProduct("Honey", 9.00, "30.12.2027", 304, 0.50, 82.4, 20)
        };

        Object[] vNFP = {
            new NonFoodProduct("Laptop", 3500.00, "Lenovo", "Grey", "Aluminium", 24, true),
            new NonFoodProduct("Headphones", 250.00, "Sony", "Black", "Plastic", 12, true),
            new NonFoodProduct("Backpack", 180.00, "Nike", "Blue", "Polyester", 12, false),
            new NonFoodProduct("Water Bottle", 45.00, "Adidas", "Red", "Stainless Steel", 6, false),
            new NonFoodProduct("Desk Lamp", 120.00, "Philips", "White", "Metal", 24, true),
            new NonFoodProduct("Smartphone", 2800.00, "Samsung", "Black", "Glass", 24, true),
            new NonFoodProduct("Towel", 55.00, "IKEA", "Green", "Cotton", 6, false),
            new NonFoodProduct("Watch", 450.00, "Casio", "Silver", "Stainless Steel", 24, true),
            new NonFoodProduct("Chair", 300.00, "IKEA", "Brown", "Wood", 12, false),
            new NonFoodProduct("Coffee Mug", 35.00, "Tefal", "White", "Ceramic", 6, true)
        };


        for (Object p : vFP) {
            System.out.println(p);
        }

        for (Object p : vNFP) {
            System.out.println(p);
        }



        Object[] vectorPhysicalProduct = {

                new PhysicalProduct("Laptop", 3200.0, "argintiu", "aluminiu", 1.8, 24, 12),
                new PhysicalProduct("Casti", 150.0, "negru", "plastic", 0.3, 12, 40),
                new PhysicalProduct("Frigider", 2800.0, "alb", "metal", 55.0, 48, 5),
                new PhysicalProduct("Scaun", 400.0, "gri", "textil", 9.5, 36, 0),
                new PhysicalProduct("Telefon", 2100.0, "albastru", "sticla", 0.2, 24, 20),
                new PhysicalProduct("Televizor", 3500.0, "negru", "plastic", 14.0, 60, 8),
                new PhysicalProduct("Cafetiera", 280.0, "rosu", "metal", 3.2, 12, 25),
                new PhysicalProduct("Aspirator", 650.0, "gri", "plastic", 6.5, 24, 15),
                new PhysicalProduct("Monitor", 1100.0, "negru", "plastic", 4.8, 36, 10),
                new PhysicalProduct("Tastatura", 90.0, "alb", "plastic", 0.7, 6, 50)
        };


        for (Object pp : vectorPhysicalProduct) {
            if (pp instanceof PhysicalProduct) {    // verifica daca obiectul a fost creat ca PhysicalProduct daca da intra in if
                PhysicalProduct p = (PhysicalProduct) pp; // creez variabila p de tip produs fizic caruia ii atribui valorea lui pp transformata print cast la produs fizic
                System.out.println(p);
            }
        }

//
        Object[] vectorDigitalProduct = {
                new DigitalProduct("Photoshop", 350.0, "Windows", "Engleza", "EXE", 3200.5, "PS-1045-1982"),
                new DigitalProduct("Antivirus", 120.0, "Android", "Romana", "APK", 85.0, "AV-7731-0042"),
                new DigitalProduct("Joc Aventura", 250.0, "Windows", "Engleza", "ZIP", 5400.0, "JA-5521-9087"),
                new DigitalProduct("Ebook Java", 30.0, "Web", "Romana", "PDF", 4.5, "EB-1200-3345"),
                new DigitalProduct("Editor Video", 480.0, "Windows", "Engleza", "EXE", 1800.0, "EV-9086-1123"),
                new DigitalProduct("VPN Securizat", 60.0, "iOS", "Engleza", "IPA", 45.0, "VP-2204-7781"),
                new DigitalProduct("Curs Video Python", 199.0, "Web", "Romana", "MP4", 2400.0, "CP-3318-4402"),
                new DigitalProduct("Aplicatie Fitness", 45.0, "Android", "Romana", "APK", 120.0, "AF-8890-1156"),
                new DigitalProduct("Pachet Fonturi", 15.0, "Windows", "Engleza", "ZIP", 18.5, "PF-4472-9930"),
                new DigitalProduct("Audiobook", 55.0, "iOS", "Romana", "MP3", 650.0, "AB-6015-2287")
        };
        for (Object pd : vectorDigitalProduct) {
            if (pd instanceof DigitalProduct) {
                DigitalProduct l = (DigitalProduct) pd;
                System.out.println(l);
            }
        }

    }
}
