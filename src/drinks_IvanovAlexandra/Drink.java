package drinks_IvanovAlexandra;

import common_operations.ProductOperations;

/*
Cerinta: "o interfață sau o clasă abstractă care să conțină 2 metode care vor fi implementate în clase. O
clasă părinte din care să fie derivate următoarele două clase."

Clasa Parinte
 */
public class Drink implements ProductOperations {
    protected double price;
    private String name;
    private int mililiters;
    private boolean plastic; //0 aluminum 1 plastic       bottle
    private boolean cap; //0 screwcap 1 popcap
    
    
    public Drink(){
    this.price = 0;
    this.name = "unknown";
    this.mililiters = 1000;
    this.plastic = true;
    this.cap = false;
    }
    //name mils price bottle cap
    public Drink(String name, int mililiters, double price, boolean plastic, boolean cap){
    this.mililiters = mililiters;
    this.name = name;
    this.price = price;
    this.plastic = plastic;
    this.cap = cap;}
    
    public Drink(Drink s){
    this.name = s.name;
    this.price = s.price;
    this.mililiters = s.mililiters;
    this.plastic = s.plastic;
    this.cap = s.cap;
    
    
        }
    
    //setters for all of these
    
    public void setPrice(double d ){
    this.price = d;
   }
    public void setName(String n){
    this.name = n;
   }
    public void setAmount(int m){
    this.mililiters = m;
   }
    public void setBottle(boolean g ){
    this.plastic = g;
   }
    public void setCap(boolean c ){
    this.cap = c;
   }
    
    
    //getters for all of these
    
    public double getPrice(){
    return price;}
    
    public String getName(){
    return name;}
    
    public int getAmount(){
    return mililiters;
   }
    public boolean getBottle(){
    return plastic;
   }
    public String getBottle2(){
    return plastic ? "plastic" : "aluminum";
   }
    public boolean getCap(){
    return cap;
   }
    public String getCap2(){
        return cap ? "other" : "screw-on";
    }
    
   //wauuuuu
    @Override
    

    public String toString(){
        return "Drink: " +"name: "+ getName() +" Price: " + calculatePrice() + " euros Liquid: "+ getAmount() +" "+ getBottle2() +" container "+ getCap2() + " cap";
   }

    
    
    // interface interfacing
    @Override
   public double calculatePrice(){
       double fee = 0.50;
   return this.price + fee;}
      @Override
   public void printDetails(){
       System.out.println(this.toString()); //may be changed for a different function if it is better suited from interface
       
   }
  }
