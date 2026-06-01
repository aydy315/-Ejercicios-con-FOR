import java.util.Scanner;
public class SerieExponencial {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese x: ");
        int x = entrada.nextInt();
        System.out.print("Ingrese n: ");
        int n = entrada.nextInt();
        int suma = 1;
        int potencia = 1;
        for (int i = 1; i <= n; i++) {
            potencia *= x;
            suma += potencia;
        }
        System.out.println("Resultado: " + suma);
        entrada.close();
    }
}
