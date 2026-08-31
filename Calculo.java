import java.util.Scanner;

public class Calculo {
    public static void main(String[] args) {
        final double IVA =0.21;

        Scanner Scanner = new Scanner(System.in);
        System.out.println("introduce el precio");
        double precioini = Scanner.nextDouble();
        double preciofin = precioini + (precioini *IVA );
        System.out.println("el precio es con descuento es: " + preciofin );

        Scanner.close();
    }
    

}
