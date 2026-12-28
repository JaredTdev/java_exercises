/*
    * Crear programa que muestre el producto de los primeros 10 numeros impares.
    * Primeros 10 numeros impares: 1,3,5,7,9,11,13,15,17,19.
 */
public class Multiplicar {

    public static void main(String[] args) {
        
        long productoImpares = 1;

        for(int i=1; i<20; i +=2 ){

            productoImpares = productoImpares * i;
        }

        System.out.println("El producto de los primeros 10 impares es: " + productoImpares);

    }
    
}
