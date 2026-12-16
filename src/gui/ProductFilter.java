package gui;

import all_products.Sinem.Beverage;
import all_products.Sinem.Dessert;

public class ProductFilter {

    public static void beveragePriceAndCalories(Object[] beverages, double maxPrice, double maxCalories){

        boolean found = false;

        for(Object obj : beverages){
            Beverage beverage = (Beverage) obj;

            if(beverage.price <= maxPrice && beverage.getCalories() <= maxCalories){

                System.out.println(beverage);
                found = true;
            }
        }

        if(!found){
            System.out.println("No beverages that match the condition.");
        }
    }

    public static void dessertSugarAndCalories(Object[] desserts, double maxSugar, double maxCalories){

        boolean found = false;

        for(Object obj : desserts){
            Dessert dessert = (Dessert) obj;

            if(dessert.getSugarContent() <= maxSugar &&
            dessert.getCalories() <= maxCalories){

                System.out.println(dessert);
                found = true;
            }
        }

        if(!found){
            System.out.println("No desserts that match the condition.");
        }
    }
}
