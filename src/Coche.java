/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO
 */
public class Coche extends Vehiculo {
    
    private int numeroDePuertas;
    
    public Coche(String marca, int velocidadMaxima, int numeroDePuertas){
        super(marca, velocidadMaxima);
        this.numeroDePuertas = numeroDePuertas;
    }

@Override // esto lo que hace es modificar la linea de mostrar info y agrega mostrar puertas 
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Número de puertas: " + numeroDePuertas);
    }



}
    

