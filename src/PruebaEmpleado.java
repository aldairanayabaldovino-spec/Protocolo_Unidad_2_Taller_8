/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO
 */
public class PruebaEmpleado {
    
    public static void main (String[] args){
        
         Empleado empleado1 = new Empleado ("carlos", 2300000);
    
         Gerente gerente1 = new Gerente ("laura", 4700000, " tecnologia");
         
         System.out.println("EMPLEADO");
         empleado1.mostrarDetalles();
         
         System.out.println("");
         
         System.out.println("GERENTE");
         gerente1.mostrarDetalles();
    
    
    }
    
}
