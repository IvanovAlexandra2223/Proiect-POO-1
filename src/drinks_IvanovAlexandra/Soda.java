package drinks_IvanovAlexandra;/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class Soda extends Drink{
    private int kcal;
    private int sugaramt;
    private boolean carbonation;
    private boolean iced;
    private boolean stevia;
    
    public Soda(){
        super();
        this.kcal = 0;
        this.sugaramt = 0;
    }
    
    public Soda(String name, int mililiters, double price, boolean plastic, boolean cap, int kcal, int sugaramt, boolean carb, boolean ice, boolean stev){
        super(name,mililiters,price, plastic, cap);
        this.kcal = kcal;
        this.sugaramt = sugaramt;
        this.carbonation = carb;
        this.iced = ice;
        this.stevia = stev;
    }
   public Soda(Soda C){
   super(C);
   this.kcal = C.kcal;
   this.sugaramt = C.sugaramt;
   this.carbonation = C.carbonation;
   this.iced = C.iced;
   this.stevia = C.stevia;
   
   

   }


   //setters 
   public void setKcal(int k ){
   this.kcal = k;
   }
   public void setsugar(int k ){
   this.sugaramt = k;
   }
   public void setCarbonation(boolean k ){
   this.carbonation = k;
   }
   public void setIce(boolean k ){
   this.iced = k;
   }
   public void setFake(boolean k ){
   this.stevia = k;
   }
   
   //getters
   public int getKcal(){
   return kcal;
   }
   public int getSugar(){
   return sugaramt;
   }
   public boolean getCarbonation(){
   return carbonation;
   }
   public String getCarbonation2(){
   return carbonation?"carbonated":"not carbonated";
   }
   public boolean getIce(){
   return iced;
   }
   public String getIce2(){
   return iced?"iced":"not iced";
   }
   public boolean getFake(){
   return stevia;
   }
   public String getFake2(){
   return stevia?"dietary":"regular";
   }
   
   @Override
   public String toString(){
        return "Soda" + "(" + getFake2() + ")" +": " +"name: "+ getName() +" Price: " + calculatePrice() + " euros Liquid: "+ getAmount() +" "+ getBottle2() +" container "+ getCap2() + " cap " + getSugar() + " g sugar/mg stevia " + getKcal() + " kcal " + getCarbonation2() +" "+ getIce2();
        
        
   }
   
   
   
   
   
   
   // interface interfacing (2)
    @Override
   public double calculatePrice(){
       double fee = 0.50;
       double fee2 = iced?0.50:0;
   return this.price + fee + fee2;}
      @Override
   public void printDetails(){
       System.out.println(this.toString()); //may be changed for a different function if it is better suited from interface
       
   }
   }