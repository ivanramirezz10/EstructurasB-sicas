import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Ej_LosPendientes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            int numPendientes = sc.nextInt();
            if (numPendientes == 0) {
                break;
            }
            int[] Pendientes = leerPendientes(sc, numPendientes);
            int parejas = contarParejas(Pendientes);
            System.out.println(parejas);
        }
    }
    public static int[] leerPendientes(Scanner sc, int cantidadPendientes) {
        int[] pendientes = new int[cantidadPendientes];
        for (int i = 0; i < cantidadPendientes; i++) {
            pendientes[i] = sc.nextInt();
        }
        return pendientes;
    }
    public static int contarParejas(int[] pendientes) {
        Map<Integer, Integer> frecuencia = new HashMap<>();
        int parejas = 0;
        for(int modelo : pendientes) {
            int cuentaActual = frecuencia.getOrDefault(modelo, 0) + 1;
            if(cuentaActual == 2){
                parejas++;
                frecuencia.put(modelo, 0);
            }else {
                frecuencia.put(modelo, cuentaActual);
            }
        }
        return parejas;
    }
}
