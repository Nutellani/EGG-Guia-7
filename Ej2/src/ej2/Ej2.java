/*
2. Definir una Clase que contenga algún tipo de dato de tipo array y agregue el código para 
generar y capturar una excepción ArrayIndexOutOfBoundsException (índice de arreglo 
fuera de rango).
 */
package ej2;

public class Ej2 {

    public static void main(String[] args) {

        Integer[] numeros = new Integer[2];

        try {
            System.out.println(numeros[numeros.length-1]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("NADAAAA estas queriendo ");
        }

    }

}
