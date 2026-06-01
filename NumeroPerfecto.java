import java.util.Scanner;
public class NumeroPerfecto {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int n = entrada.nextInt();
        int suma = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                suma += i;
            }
        }
        if (suma == n) {
            System.out.println("Es un número perfecto");
        } else {
            System.out.println("No es un número perfecto");
        }
        entrada.close();
    }
}
