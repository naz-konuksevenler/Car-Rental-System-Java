/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package araçkiralamasistemi;

/**
 *
 * @author Casper
 */
public abstract class Vehicle {
    
    private String model;
    private boolean isRented;
    
    public Vehicle(String model){
        this.model = model;
        this.isRented = false;
    }
    
    public void rent(){
        this.isRented = true;
        System.out.println(getModel() + " is rented.");
    }
    
    public abstract void startEngine();
    
    public String getModel(){
        return model;
    }
    public void setModel(String model){
        this.model = model; 
    }
    public boolean isRented(){
        return isRented;
    }
    public void setIsRented(boolean isRented){
        this.isRented = isRented;
    }
}
