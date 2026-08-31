import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        ejercicio1();
    }

    public static void ejercicio1() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese un número: ");
        int numero = Integer.parseInt(scanner.nextLine());

        if (numero % 2 == 0) {
            System.out.println("Es divisible entre 2");
        } else {
            System.out.println("No es divisible entre 2");
        }

        scanner.close();
    }
}
