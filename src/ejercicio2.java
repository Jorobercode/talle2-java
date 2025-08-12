import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {

        //Comparador de edad

        Scanner scanner = new Scanner(System.in);

        System.out.println("Hola para poder comparar la edad voy a necesitar los siguientes datos");

        System.out.print("Ingresa la edad de Pepito: ");
        int edadPepe = scanner.nextInt();

        System.out.print("Ingresa la edad de Juan: ");
        int edadJuan = scanner.nextInt();

        System.out.println("¿Pepito es mayor que Juan? :" + (edadPepe > edadJuan));

        System.out.println("¿Pepito es menor que Juan? :" + (edadPepe < edadJuan));

        System.out.println("¿Pepito y Juan tienen la misma edad? :" + (edadPepe == edadJuan));

        scanner.close();
    }
}