public class ConteoPrimos {
    public static void main(String[] args) {
        int inicio = 1, fin = 100, contador = 0;
        for (int i = inicio; i <= fin; i++) {
            int divisores = 0;
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) divisores++;
            }
            if (divisores == 2) {
                contador++;
            }
        }
        System.out.println("Cantidad de números primos: " + contador);
    }
}
