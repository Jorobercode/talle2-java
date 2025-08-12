import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        //calculadora
        Scanner scanner = new Scanner(System.in);

        System.out.println("Hola, bienvenido a nuestra bascula, acá podras calcular tu indice de masa coporal");
        System.out.println("para ello voy a necesitar dos datos");

        System.out.print("ingresa tu peso actual en kilogramos: ");
        double peso = scanner.nextDouble();

        System.out.print("Ingresa tu estatura e metros: ");
        double estatura = scanner.nextDouble();

        double imc = peso / (estatura * estatura);
        int imcInt = (int) imc;

        System.out.println("Su IMC exacto es: " + imc);
        System.out.println("su IMC aproximado es: " + imcInt);

        scanner.close();




    }
}
