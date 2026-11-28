/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package araçkiralamasistemi;

/**
 *
 * @author Casper
 */
public class Tesla extends Vehicle implements ElectricChargable{
    
    public Tesla(String model){
        super(model);
    }
    
    @Override
    public void startEngine(){
        System.out.println(getModel() + " is working.");
    }
    
    @Override
    public void chargeBattery(){
        System.out.println(getModel() + " is being charged.");   
    }
}
