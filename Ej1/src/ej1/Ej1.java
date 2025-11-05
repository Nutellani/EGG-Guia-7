/*
1. Inicializar un objeto de la clase Persona ejercicio 7 de la guía POO, a null y tratar de 
invocar el método esMayorDeEdad() a través de ese objeto. Luego, englobe el código 
con una cláusula try-catch para probar la nueva excepción que debe ser controlada. 
*/
package ej1;

public class Ej1 {

    public static void main(String[] args) {

        Persona persona = null; // Por defecto el valor de los objetos es null, es lo mismo que darle el valor de null a persona1
        try {
            persona.toString();
        } catch (NullPointerException e) {
            System.err.println("Che chikitin que hiciste quisiste mostrar un NullPointerException ?? " + e + " <-- lel");
        } catch (Exception e) {
            System.err.println("Error general (que no va a mostrar we): " + e);
        }
    }

}
