
package data;

import all_products.PatrascuMarian.DigitalProduct;
import all_products.PatrascuMarian.PhysicalProduct;
import all_products.Sinem.Beverage;
import all_products.Sinem.Dessert;
import all_products.TanasuicaMarius.FoodProduct;
import all_products.TanasuicaMarius.NonFoodProduct;

import drinks_IvanovAlexandra.Drink;
import drinks_IvanovAlexandra.MineralWater;
import drinks_IvanovAlexandra.Soda;

import fruits_KrylovaKateryna.Apple;
import fruits_KrylovaKateryna.Fruit;
import fruits_KrylovaKateryna.Orange;

import vegetables_StegaruSorin.Pepper;
import vegetables_StegaruSorin.Tomato;
import vegetables_StegaruSorin.Vegetable;

import java.util.ArrayList;
import java.util.Arrays;

public class ProductLists {

    // Vegetables
    public static final ArrayList<Vegetable> vegetables = new ArrayList<>();
    public static final ArrayList<Tomato> tomatoes = new ArrayList<>();
    public static final ArrayList<Pepper> peppers = new ArrayList<>();
    public static final ArrayList<Vegetable> allVegetables = new ArrayList<>();

    // Drinks
    public static final ArrayList<Drink> drinq = new ArrayList<>();
    public static final ArrayList<MineralWater> water = new ArrayList<>();
    public static final ArrayList<Soda> soder = new ArrayList<>();
    public static final ArrayList<Drink> allDrinks = new ArrayList<>();

    // Fruits
    public static final ArrayList<Apple> apples = new ArrayList<>();
    public static final ArrayList<Orange> oranges = new ArrayList<>();
    public static final ArrayList<Fruit> allFruits = new ArrayList<>();

    // Food and non-food products
    public static final ArrayList<FoodProduct> foodProducts = new ArrayList<>();
    public static final ArrayList<NonFoodProduct> nonFoodProducts = new ArrayList<>();

    // Physical and digital products
    public static final ArrayList<PhysicalProduct> vectorPhysicalProduct = new ArrayList<>();
    public static final ArrayList<DigitalProduct> vectorDigitalProduct = new ArrayList<>();

    // Beverages and desserts
    public static final ArrayList<Beverage> beverages = new ArrayList<>();
    public static final ArrayList<Dessert> desserts = new ArrayList<>();

    static {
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



        drinq.add(new Drink("Tio", 30, 3, true, true));
        drinq.add(new Drink("Cocola", 300, 10, false, true));
        drinq.add(new Drink("Sunny D", 100, 7, true, false));
        drinq.add(new Drink("woeter", 30, 3, false, false));
        drinq.add(new Drink("aaaaa", 1000, 1, true, false));
        drinq.add(new Drink("Sprong", 2000, 5.5, true, true));
        drinq.add(new Drink("Gogo", 350, 10, true, true));
        drinq.add(new Drink("Empty glass", 0, 999999, false, false));
        drinq.add(new Drink("??????", 9999999, 1, true, true));
        drinq.add(new Drink("Pilk", 1000, 20, false, true));

        soder.add(new Soda("Fanta", 1000, 7, true, true, 5000, 300, true, true, false));
        soder.add(new Soda("Root beer", 300, 10.50, false, false, 300, 50, true, false, false));
        soder.add(new Soda("Doctor pepper", 200, 11.10, false, false, 340, 10, true, true, false));
        soder.add(new Soda("Titi", 500, 4.70, true, true, 700, 100, true, true, false));
        soder.add(new Soda("Carbonated Milk", 5000, 10000, true, true, 0, 10, false, true, true));
        soder.add(new Soda("Jooce", 300, 10, false, false, 360, 120, true, false, false));
        soder.add(new Soda("Lil' Juic", 500, 0, true, true, 0, 0, true, true, false));
        soder.add(new Soda("Pepsi", 300, 11, false, false, 320, 70, true, false, false));
        soder.add(new Soda("Doctor pepper", 200, 11, false, false, 340, 10, true, true, true));
        soder.add(new Soda("Tedi", 300, 7, false, false, 600, 20, false, false, false));

        water.add(new MineralWater());
        water.add(new MineralWater("Bucovina", 500, 5, true, false, true, true));
        water.add(new MineralWater("Carpati", 500, 5.20, true, false, false, false));
        water.add(new MineralWater("Brazii de sus", 1000, 7, true, false, true, false));
        water.add(new MineralWater("Spring", 1000, 4, true, false, true, false));
        water.add(new MineralWater("Liquid Death", 500, 3, false, true, true, false));
        water.add(new MineralWater("Sportiti", 500, 5, true, false, false, false));
        water.add(new MineralWater("Apa de canal", 5000, 1, true, false, false, false));
        water.add(new MineralWater("Rugita", 500, 2, true, false, false, true));
        water.add(new MineralWater("Harghita", 1000, 5, true, false, false, false));

        allDrinks.addAll(drinq);
        allDrinks.addAll(soder);
        allDrinks.addAll(water);



        apples.add(new Apple("Apple", 180, 12.5, "Romania", true, "Red", "Golden", false, 7, 7.5));
        apples.add(new Apple("Apple", 150, 10.0, "Poland", true, "Green", "Granny Smith", false, 3, 7.0));
        apples.add(new Apple("Apple", 200, 15.0, "Romania", true, "Red", "Fuji", true, 9, 8.0));
        apples.add(new Apple("Apple", 170, 11.0, "Moldova", false, "Yellow", "Golden", false, 6, 7.2));
        apples.add(new Apple("Apple", 220, 18.0, "Italy", true, "Red", "Gala", true, 8, 8.5));
        apples.add(new Apple("Apple", 140, 9.5, "Romania", true, "Green", "Granny Smith", false, 2, 6.8));
        apples.add(new Apple("Apple", 190, 13.0, "Poland", false, "Red", "Jonagold", false, 5, 7.8));
        apples.add(new Apple("Apple", 160, 14.0, "Romania", true, "Red", "Idared", true, 4, 7.1));
        apples.add(new Apple("Apple", 210, 16.5, "Italy", true, "Yellow", "Golden", true, 8, 8.3));
        apples.add(new Apple("Apple", 175, 12.0, "Moldova", true, "Red", "Fuji", false, 9, 7.6));

        oranges.add(new Orange("Orange", 250, 10.0, "Spain", true, "Orange", true, 4.0, true));
        oranges.add(new Orange("Orange", 200, 8.5, "Greece", true, "Orange", false, 5.5, false));
        oranges.add(new Orange("Orange", 300, 12.0, "Spain", true, "Orange", true, 3.5, true));
        oranges.add(new Orange("Orange", 180, 7.0, "Egypt", false, "Orange", false, 6.0, false));
        oranges.add(new Orange("Orange", 270, 11.0, "Italy", true, "Orange", true, 4.2, true));
        oranges.add(new Orange("Orange", 220, 9.0, "Greece", true, "Orange", false, 5.0, true));
        oranges.add(new Orange("Orange", 240, 10.5, "Spain", false, "Orange", true, 4.5, false));
        oranges.add(new Orange("Orange", 310, 13.0, "Italy", true, "Orange", true, 3.8, true));
        oranges.add(new Orange("Orange", 190, 7.5, "Egypt", true, "Orange", false, 5.8, false));
        oranges.add(new Orange("Orange", 260, 11.5, "Spain", true, "Orange", false, 4.8, true));

        allFruits.addAll(apples);
        allFruits.addAll(oranges);



        foodProducts.add(new FoodProduct("Apple", 1.50, "15.12.2026", 52, 0.18, 10.4, 4));
        foodProducts.add(new FoodProduct("Banana", 2.00, "10.12.2026", 89, 0.12, 12.2, 5));
        foodProducts.add(new FoodProduct("Milk", 3.50, "05.12.2026", 61, 1.03, 5.0, 4));
        foodProducts.add(new FoodProduct("Chocolate", 5.00, "20.06.2027", 546, 0.10, 59.4, 20));
        foodProducts.add(new FoodProduct("Bread", 4.00, "08.12.2026", 265, 0.50, 5.0, 20));
        foodProducts.add(new FoodProduct("Yogurt", 2.50, "12.12.2026", 59, 0.15, 3.2, 4));
        foodProducts.add(new FoodProduct("Orange Juice", 6.00, "07.12.2026", 45, 1.00, 8.4, 4));
        foodProducts.add(new FoodProduct("Cheese", 8.50, "15.01.2027", 402, 0.25, 1.3, 4));
        foodProducts.add(new FoodProduct("Strawberries", 7.00, "06.12.2026", 32, 0.30, 4.9, 4));
        foodProducts.add(new FoodProduct("Honey", 9.00, "30.12.2027", 304, 0.50, 82.4, 20));

        nonFoodProducts.add(new NonFoodProduct("Laptop", 3500.00, "Lenovo", "Grey", "Aluminium", 24, true));
        nonFoodProducts.add(new NonFoodProduct("Headphones", 250.00, "Sony", "Black", "Plastic", 12, true));
        nonFoodProducts.add(new NonFoodProduct("Backpack", 180.00, "Nike", "Blue", "Polyester", 12, false));
        nonFoodProducts.add(new NonFoodProduct("Water Bottle", 45.00, "Adidas", "Red", "Stainless Steel", 6, false));
        nonFoodProducts.add(new NonFoodProduct("Desk Lamp", 120.00, "Philips", "White", "Metal", 24, true));
        nonFoodProducts.add(new NonFoodProduct("Smartphone", 2800.00, "Samsung", "Black", "Glass", 24, true));
        nonFoodProducts.add(new NonFoodProduct("Towel", 55.00, "IKEA", "Green", "Cotton", 6, false));
        nonFoodProducts.add(new NonFoodProduct("Watch", 450.00, "Casio", "Silver", "Stainless Steel", 24, true));
        nonFoodProducts.add(new NonFoodProduct("Chair", 300.00, "IKEA", "Brown", "Wood", 12, false));
        nonFoodProducts.add(new NonFoodProduct("Coffee Mug", 35.00, "Tefal", "White", "Ceramic", 6, true));



        vectorPhysicalProduct.add(new PhysicalProduct("Laptop", 3200.0, "argintiu", "aluminiu", 1.8, 24, 12));
        vectorPhysicalProduct.add(new PhysicalProduct("Casti", 150.0, "negru", "plastic", 0.3, 12, 40));
        vectorPhysicalProduct.add(new PhysicalProduct("Frigider", 2800.0, "alb", "metal", 55.0, 48, 5));
        vectorPhysicalProduct.add(new PhysicalProduct("Laptop", 4100.0, "negru", "aluminiu", 2.1, 36, 6));
        vectorPhysicalProduct.add(new PhysicalProduct("Telefon", 2100.0, "albastru", "sticla", 0.2, 24, 20));
        vectorPhysicalProduct.add(new PhysicalProduct("Televizor", 3500.0, "negru", "plastic", 14.0, 60, 8));
        vectorPhysicalProduct.add(new PhysicalProduct("Cafetiera", 280.0, "rosu", "metal", 3.2, 12, 25));
        vectorPhysicalProduct.add(new PhysicalProduct("Casti", 320.0, "alb", "plastic", 0.4, 24, 18));
        vectorPhysicalProduct.add(new PhysicalProduct("Monitor", 1100.0, "negru", "plastic", 4.8, 36, 10));
        vectorPhysicalProduct.add(new PhysicalProduct("Laptop", 1900.0, "gri", "plastic", 1.6, 12, 30));

        vectorDigitalProduct.add(new DigitalProduct("Photoshop", 350.0, "Windows", "Engleza", "EXE", 3200.5, "PS-1045-1982"));
        vectorDigitalProduct.add(new DigitalProduct("Antivirus", 120.0, "Android", "Romana", "APK", 85.0, "AV-7731-0042"));
        vectorDigitalProduct.add(new DigitalProduct("Joc Aventura", 250.0, "Windows", "Engleza", "ZIP", 5400.0, "JA-5521-9087"));
        vectorDigitalProduct.add(new DigitalProduct("Antivirus", 90.0, "Windows", "Romana", "EXE", 210.0, "AV-1102-5567"));
        vectorDigitalProduct.add(new DigitalProduct("Editor Video", 480.0, "Windows", "Engleza", "EXE", 1800.0, "EV-9086-1123"));
        vectorDigitalProduct.add(new DigitalProduct("Antivirus", 75.0, "iOS", "Engleza", "IPA", 60.0, "AV-9921-3340"));
        vectorDigitalProduct.add(new DigitalProduct("Curs Video Python", 199.0, "Web", "Romana", "MP4", 2400.0, "CP-3318-4402"));
        vectorDigitalProduct.add(new DigitalProduct("Aplicatie Fitness", 45.0, "Android", "Romana", "APK", 120.0, "AF-8890-1156"));
        vectorDigitalProduct.add(new DigitalProduct("Photoshop", 310.0, "Windows", "Romana", "EXE", 2800.0, "PS-7710-4425"));
        vectorDigitalProduct.add(new DigitalProduct("Audiobook", 55.0, "iOS", "Romana", "MP3", 650.0, "AB-6015-2287"));



        Object[] desserts = {
                new Dessert("Tiramisu", 5.50, "08/12/2026", 450,0.50, 35, 4, "Italian Dessert", true, 500),
                new Dessert("Mochi", 4.50, "10/12/2026", 500, 0.50, 40, 4, "Japanese Rice Cake", false, 500),
                new Dessert("Dango", 4.00, "10/12/2026", 850, 0.50, 100,4, "Japanese Rice Dumpling", false, 500),
                new Dessert("Fruit Cake", 4.50, "12/12/2026", 1650, 0.5, 125, 20, "Traditional Fruit Cake", false, 500),
                new Dessert("Waffle", 6.00, "05/12/2026", 1400, 0.5, 100, 4, "Belgian Dessert", true, 500),
                new Dessert("Baklava", 7.00, "08/12/2026", 2200, 0.5, 150, 20, "Turkish Pastry Dessert", false, 500),
                new Dessert("Magnolia", 5.00, "06/12/2026", 750, 0.50, 65, 4, "Milk Pudding Dessert", false, 500),
                new Dessert("San Sebastian Cheesecake", 6.50, "07/12/2026", 1750, 0.50, 100, 4, "Basque Cheesecake", false, 500),
                new Dessert("Pavlova", 6.00, "06/12/2026", 1250, 0.50, 140, 4, "Meringue-Based Dessert", false, 500),
                new Dessert("Creme Brulee", 5.50, "07/12/2026", 650, 0.20, 55, 4, "French Custard Dessert", false, 200)
        };
        Object[] beverages = {
                new Beverage("Ayran",6.3, " 15/12/2026",100, 100, 4.0, 6, "Yogurt based", false, 0.20),
                new Beverage("Ice Tea", 6, "7/12/2026", 90, 240, 30, 2, "Cold brewed tea", false, 0.50),
                new Beverage("Orange Juice", 10, "9/12/2026", 50, 250, 21, 4, "Fruit Juice", false, 1),
                new Beverage("Whiskey", 76, "02/12/2029", 60, 40, 100, 13, "Alcoholic Spirit", false, 0.70),
                new Beverage("Martini", 215, "02/01/2027", 125, 110, 1, -18, "Alcoholic Cocktail", false, 0.75),
                new Beverage("Coke",25, "02/05/2027", 42, 0.33, 35, 4, "Soft Drink", true, 0.33),
                new Beverage("Mineral Water", 1, "20/12/2026", 0, 0.5, 0, 4, "Mineral Water", true, 0.5),
                new Beverage("Kefir", 1.80, "15/12/2026", 250, 0.50, 20, 4, "Fermented Milk Drink", false, 0.50),
                new Beverage("Lemonade", 1.80, "20/12/2026", 200, 0.50, 45,4, "Lemon Drink", false, 0.50),
                new Beverage("Energy Drink", 2.50, "15/06/2027", 225,0.50, 55, 4, "Energy Drink", true, 0.50)
        };

    }
}
