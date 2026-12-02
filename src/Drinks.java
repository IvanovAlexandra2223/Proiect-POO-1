
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

/**
 *
 * @author User
 */
public class Drinks {

    public static void main(String[] args) {
       Soda a = new Soda();
       System.out.println(a.calculatePrice());
       a.printDetails();
       //String name, int mililiters, double price, boolean plastic, boolean cap, int kcal, int sugaramt, boolean carb, boolean iced, boolean stevia){
       Drink aa = new Drink();
       Soda b = new Soda("Colacola", 220, 30.0, false, true, 400, 30, true, true, true);
       Soda c = new Soda(b);
       c.setCarbonation(true);
       
       
        
       System.out.println(b);
    }
}
