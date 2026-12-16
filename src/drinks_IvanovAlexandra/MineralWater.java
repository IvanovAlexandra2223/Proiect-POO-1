package drinks_IvanovAlexandra;/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class MineralWater extends Drink{
    private boolean carbonation;
    private boolean refrigerated;
    

    //constructors
    public MineralWater(){
    super();
    this.carbonation = false;
    this.refrigerated = false;
    }
    
    public MineralWater(String name, int mililiters, double price, boolean plastic, boolean cap, boolean carb, boolean ref){
        super(name,mililiters,price, plastic, cap);
        this.carbonation = carb;
        this.refrigerated = ref;
    }
    public MineralWater(MineralWater c){
        super(c);
        this.carbonation = c.carbonation;
        this.refrigerated = c.refrigerated;
    }
    
    //setters..... getters.....
    
    public void setCarbonation(boolean c){
        this.carbonation = c;
    }
    public void setCold(boolean c){
        this.refrigerated = c;
    }
    
    //. . . ..
    
    public boolean getCarbonation(){
        return carbonation;
    }
    public String getCarbonation2(){
        return carbonation?"carbonated":"not carbonated";
    }
    
    
    public boolean getCold(){
        return refrigerated;
    }
    public String getCold2(){
        return refrigerated?"refrigerated":"not refrigerated";
        
    }
    @Override
    public String toString(){
    return "Mineral water: " +"name: "+ getName() +" Price: " + calculatePrice() + " euros Liquid: "+ getAmount() +" "+ getBottle2() +" container "+ getCap2() + " cap " + getCarbonation2() + " and " + getCold2();
    }
}