import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Comparador de edades

        System.out.println("En esta ocacion vamos a calcular la edad de dos personas");
        System.out.print("Ingresa la edad de la primera persona: ");
        int edad1 = scanner.nextInt();

        System.out.print("Ingresa la edad de la segunda persona: ");
        int edad2 = scanner.nextInt();

        boolean mayores18 = (edad1 > 18 ) && (edad2 > 18);
        boolean mayores30 = (edad1 > 30 ) && (edad2 > 30);
        boolean mayores50 = (edad1 > 50 ) || (edad2 > 50);

        System.out.println("¿Las dos personas son mayores de de 18?: " + mayores18);
        System.out.println("¿Las dos personas son mayores de de 30?: " + mayores30);
        System.out.println("¿alguna persona es mayor de 50: " + mayores50);

        scanner.close();
    }
}