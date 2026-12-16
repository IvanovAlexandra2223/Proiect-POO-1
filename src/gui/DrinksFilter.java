/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;
import java.util.ArrayList;

import drinks_IvanovAlexandra.Drink;
import drinks_IvanovAlexandra.Soda;
import drinks_IvanovAlexandra.MineralWater;
/**
 *
 * @author User
 */
public class DrinksFilter {
    
    //Filtering by size and price
    public static void filterBySizeDrink(ArrayList<Drink> drinkk , int ml, double prc){
        boolean f = false;
        
        
        for (int i =0; i < drinkk.size(); i++){
           int ml2 = drinkk.get(i).getAmount();
           double prc2 = drinkk.get(i).getPrice();
            if(ml2 <= ml && prc2 <= prc){
                System.out.println(drinkk.get(i));
                f = true;
            }
        if (!f) {
            System.out.println("none of them! sorry");
        }
    }
        
    }
    

    // Amount and price
    
        public static void filterBySizeSoda(ArrayList<Soda> sodaa , int ml, double prc){
        boolean f = false;
        
        
        for (int i =0; i < sodaa.size(); i++){
           int ml2 = sodaa.get(i).getAmount();
           double prc2 = sodaa.get(i).getPrice();
            if(ml2 <= ml && prc2 <= prc){
                System.out.println(sodaa.get(i));
                f = true;
            }
        }
        if (!f) {
            System.out.println("none of them! sorry");
    }
        
    }
    
        
            public static void filterBySizeWater(ArrayList<MineralWater> drinkk , int ml, double prc){
        boolean f = false;
        
        
        for (int i =0; i < drinkk.size(); i++){
           int ml2 = drinkk.get(i).getAmount();
           double prc2 = drinkk.get(i).getPrice();
            if(ml2 <= ml && prc2 <= prc){
                System.out.println(drinkk.get(i));
                f = true;
            }
        if (!f) {
            System.out.println("none of them! sorry");
        }
    }
}
            
        public static void filterByTastyWater(ArrayList<MineralWater> drinkk , boolean c, boolean cl){
        boolean f = false;
        
        
        for (int i =0; i < drinkk.size(); i++){
           boolean l2 = (drinkk.get(i).getCold()==cl);
           boolean c2 = (drinkk.get(i).getCarbonation()==c);
            if(l2 && c2){
                System.out.println(drinkk.get(i));
                f = true;
            }
        if (!f) {
            System.out.println("none of them! sorry");
        }
        }
        }
        
        public static void filterByTastySoda(ArrayList<Soda> drinkk , boolean c, boolean cl){
        boolean f = false;
        
        
        for (int i =0; i < drinkk.size(); i++){
           boolean l2 = (drinkk.get(i).getIce()==cl);
           boolean c2 = (drinkk.get(i).getCarbonation()==c);
            if(l2 && c2){
                System.out.println(drinkk.get(i));
                f = true;
            }
        if (!f) {
            System.out.println("none of them! sorry");
        }
        }
        }
    public static void filterNameSoda(ArrayList<Soda> sodaa , String g){
        boolean f = false;
        
        
        for (int i =0; i < sodaa.size(); i++){
            String n = sodaa.get(i).getName();
            if(n.contains(g)){
                System.out.println(sodaa.get(i));
                f = true;
            }
        }
        if (!f) {
            System.out.println("none of them! sorry");
    }
    }
    
        public static void filterNameWater(ArrayList<MineralWater> sodaa , String g){
        boolean f = false;
        
        
        for (int i =0; i < sodaa.size(); i++){
            String n = sodaa.get(i).getName();
            if(n.contains(g)){
                System.out.println(sodaa.get(i));
                f = true;
            }
        }
        if (!f) {
            System.out.println("none of them! sorry");
    }
    }
        
        
                public static void filterNameDrink(ArrayList<Drink> sodaa , String g){
        boolean f = false;
        
        
        for (int i =0; i < sodaa.size(); i++){
            String n = sodaa.get(i).getName();
            if(n.contains(g)){
                System.out.println(sodaa.get(i));
                f = true;
            }
        }
        if (!f) {
            System.out.println("none of them! sorry");
    }
    }
}
        