/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package araçkiralamasistemi;

/**
 *
 * @author Casper
 */
public class Tofaş extends Vehicle{
    
    public Tofaş(String model){
        super(model);
    }
    
    @Override
    public void startEngine(){
        System.out.println(getModel()+ " is working.");
    }
}
