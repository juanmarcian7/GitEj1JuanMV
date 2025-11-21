import java.util.Scanner;

public class Ej1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hola Javier");
        System.out.println("Ingrese un numero: ");
        int numero = sc.nextInt();

        for (int i = 0; i <=numero; i++) {
            if(i % 3 == 0)
                System.out.println(i);
        }
        System.out.println("Adios");

    }
}


