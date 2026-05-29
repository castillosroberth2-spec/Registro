/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package ec.edu.espoch.registro;

import ec.edu.espoch.registro.Record.Persona;
import ec.edu.espoch.registro.Record.Product;

/**
 *
 * @author RYZEN 7
 */
public class Registro {

    public static void main(String[] args) {

        /*Persona persona = new Persona("Roberth Manchay", 20);
        System.out.println("data one:"+ persona.name());
        System.out.println("data two:"+ persona.age());*/
        Product product = new Product("Maiz", -20);
        product.displayInfo();
    }
}
