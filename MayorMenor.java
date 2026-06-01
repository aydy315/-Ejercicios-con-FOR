import java.util.Scanner;
public class MayorMenor {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] numeros = new int[5];
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese número: ");
            numeros[i] = entrada.nextInt();
        }
        int mayor = numeros[0];
        int menor = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) mayor = numeros[i];
            if (numeros[i] < menor) menor = numeros[i];
        }
        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);
        entrada.close();
    }
}
