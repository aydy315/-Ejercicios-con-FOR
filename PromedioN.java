import java.util.Scanner;
public class PromedioN {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Cantidad de números: ");
        int n = entrada.nextInt();
        int suma = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Número " + i + ": ");
            suma += entrada.nextInt();
        }
        double promedio = (double) suma / n;
        System.out.println("Promedio: " + promedio);
        entrada.close();
    }
}
