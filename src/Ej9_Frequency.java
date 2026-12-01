import java.util.Scanner;

public class Ej9_Frequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String texto = "";
        String linea = sc.nextLine();
        while (!linea.isEmpty()) {
            texto = texto + " " + linea;
            linea = sc.nextLine();
        }
        String[] palabras = texto.trim().split("\\s+");
        if (!texto.trim().isEmpty()) {
            frecuencia(palabras);
        }
    }
    public static void frecuencia(String[] palabras) {
        String[] diferentes = new String[palabras.length];
        int[] cantidades = new int[palabras.length];
        int contador = 0;
        for (int i = 0; i < palabras.length; i++) {
            int posicion = -1;
            for (int j = 0; j < contador; j++) {
                if (palabras[i].equals(diferentes[j])) {
                    posicion = j;
                }
            }
            if (posicion == -1) {
                diferentes[contador] = palabras[i];
                cantidades[contador] = 1;
                contador++;
            } else  {
                cantidades[posicion]++;
            }
        }
        for (int i = 0; i < contador; i++) {
            System.out.println(diferentes[i] + " - " + cantidades[i]);
        }
    }
}
