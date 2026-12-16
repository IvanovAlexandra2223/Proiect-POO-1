package app;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
/**
 *
 * @author User
 */


import drinks_IvanovAlexandra.Drink;
import drinks_IvanovAlexandra.MineralWater;
import drinks_IvanovAlexandra.Soda;
import gui.DrinksFilter;
import java.util.ArrayList;


public class Drinks {

    public static void main(String[] args) {
       Soda a = new Soda();
       System.out.println(a.calculatePrice());
       a.printDetails();
       //String name, int mililiters, double price, boolean plastic, boolean cap, ||  int kcal, int sugaramt, boolean carb,
       // boolean iced, boolean stevia || boolean carbonation boolean refrigeration){
       Drink aa = new Drink();
       Soda b = new Soda("Colacola", 220, 30.0, false, true, 400, 30, true, true, true);
       Soda c = new Soda(b);
       c.setCarbonation(true);
       
        System.out.println(b);
       
               
         //name mils price bottle cap
       ArrayList<Drink> drinq = new ArrayList<>();
       //ArrayList<Drink> drinq;
       Drink a1 = new Drink ("Tio",30,3,true,true);
       drinq.add(a1);
       Drink a2 = new Drink ("Cocola",300,10,false,true);
       drinq.add(a2);
       Drink a3 = new Drink ("Sunny D",100,7,true,false);
       drinq.add(a3);
       Drink a4 = new Drink ("woeter",30,3,false,false);
       drinq.add(a4);
       Drink a5 = new Drink ("aaaaa",1000,1,true,false);
       drinq.add(a5);
       Drink a6 = new Drink ("Sprong",2000,5.5,true,true);
       drinq.add(a6);
       Drink a7 = new Drink ("Gogo",350,10,true,true);
       drinq.add(a7);
       Drink a8 = new Drink ("Empty glass",0,999999,false,false);
       drinq.add(a8);
       Drink a9 = new Drink ("??????",9999999,1,true,true);
       drinq.add(a9);
       Drink a10 = new Drink ("Pilk",1000,20,false,true);
       drinq.add(a10);
       
       
       
       
       for(int i = 0;i<drinq.size();i++){
           
           drinq.get(i).printDetails();
           String name = drinq.get(i).getName();
           char firstletter = name.charAt(0);
           if (Character.toLowerCase(firstletter) == Character.toLowerCase('s')){
            System.out.println("!! FOUND !! "+drinq.get(i).toString());
                   }}
       System.out.println();
       System.out.println();
       
       // name mils price plastic? cap? kcal sugar carbonated? iced? diet?
       
       ArrayList<Soda> soder = new ArrayList<>();
       Soda b1 = new Soda ("Fanta", 1000, 7, true, true, 5000, 300, true, true, false);
       soder.add(b1);
       Soda b2 = new Soda ("Root beer", 300, 10.50, false, false, 300, 50, true, false, false);
       soder.add(b2);
       Soda b3 = new Soda ("Doctor pepper", 200, 11.10, false, false, 340, 10, true, true, false);
       soder.add(b3);
       Soda b4 = new Soda ("Titi", 500, 4.70, true, true, 700, 100, true, true, false);
       soder.add(b4);
       Soda b5 = new Soda ("Carbonated Milk", 5000, 10000, true, true, 0, 10, false, true, true);
       soder.add(b5);
       Soda b6 = new Soda ("Jooce", 300, 10, false, false, 360, 120, true, false, false);
       soder.add(b6);
       Soda b7 = new Soda ("Lil' Juic", 500, 0, true, true, 0, 0, true, true, false);
       soder.add(b7);
       Soda b8 = new Soda ("Pepsi", 300, 11, false, false, 320, 70, true, false, false);
       soder.add(b8);
       Soda b9 = new Soda ("Doctor pepper", 200, 11, false, false, 340, 10, true, true, true);
       soder.add(b9);
       Soda b10 = new Soda ("Tedi", 300, 7, false, false, 600, 20, false, false, false);
       soder.add(b10);
       
       
       for(int i = 0;i<soder.size();i++)
       soder.get(i).printDetails();
       
       
      System.out.println();
      System.out.println();
       
//name mils price plastic? cap? carbonation? cold?
      ArrayList<MineralWater> water = new ArrayList<>();
       MineralWater c1 = new MineralWater();
       water.add(c1);
       MineralWater c2 = new MineralWater("Bucovina", 500, 5,  true, false, true, true);
       water.add(c2);
       MineralWater c3 = new MineralWater("Carpati", 500, 5.20,  true, false, false, false);
       water.add(c3);
       MineralWater c4 = new MineralWater("Brazii de sus", 1000, 7,  true, false, true, false);
       water.add(c4);
       MineralWater c5 = new MineralWater("Spring", 1000,4,  true, false, true, false);
       water.add(c5);
       MineralWater c6 = new MineralWater("Liquid Death", 500, 3,  false, true, true, false);
       water.add(c6);
       MineralWater c7 = new MineralWater("Sportiti", 500, 5,  true, false, false, false);
       water.add(c7);
       MineralWater c8 = new MineralWater("Apa de canal", 5000, 1,  true, false, false, false);
       water.add(c8);
       MineralWater c9 = new MineralWater("Rugita", 500, 2,  true, false, false, true);
       water.add(c9);
       MineralWater c10 = new MineralWater("Harghita", 1000, 5,  true, false, false, false);
       water.add(c10);
       
       
       for(int i = 0;i<soder.size();i++)
       water.get(i).printDetails();
       
    System.out.println("\n \n \n \n");
       
    DrinksFilter.filterBySizeSoda(soder, 0, 0.0);
    
       System.out.println("\n \n \n \n");
       
    DrinksFilter.filterByTastySoda(soder, true, true);
    Scanner yuyu = new Scanner(System.in);
       System.out.println("Wating for a substring to search in names");
    String gg = yuyu.nextLine();
 
       System.out.println("\n \n \n Names with " + gg + ": \n");
    DrinksFilter.filterNameSoda(soder, gg);
    DrinksFilter.filterNameWater(water, gg);
    DrinksFilter.filterNameDrink(drinq, gg);
    }
}
