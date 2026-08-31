public class Ejercicio5 {
    public static void main(String[] args) {

        for (int numero = 1; numero <= 100; numero++) {
            System.out.println(numero);

            if (numero % 2 == 0 && numero % 3 == 0) {
                System.out.println("El número " + numero + " es divisible entre 2 y 3");
            }
        }
    }
}
