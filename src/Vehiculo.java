/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO
 */
public class Vehiculo {
    
    //vehiiculo
    protected String marca;
    protected int velocidadMaxima;
    
    public Vehiculo(String marca, int velocidadMaxima){
        
        this.marca = marca;
        this.velocidadMaxima = velocidadMaxima;
    }    
    
    public void mostrarInformacion(){
        
        System.out.println("marca:" + marca);
        System.out.println("Velocidad maaxima:" + velocidadMaxima + "km/h");
    }
    
}
