
import java.util.ArrayList;
import java.util.Scanner;

public class Ej3_Regalos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int posicion = sc.nextInt();
        ArrayList<Integer> portales = new ArrayList<>();
        while (sc.hasNextInt()) {
            portales.add(sc.nextInt());
        }
        while (!portales.isEmpty()) {
            int masCercano = 0;
            int distanciaMinima = Math.abs(posicion - portales.get(0));

            for (int i = 1; i < portales.size(); i++) {
                int distancia = Math.abs(posicion - portales.get(i));

                if (distancia < distanciaMinima ||
                        (distancia == distanciaMinima &&
                                portales.get(i) > portales.get(masCercano))) {
                    distanciaMinima = distancia;
                    masCercano = i;
                }
            }
            posicion = portales.get(masCercano);
            System.out.print(posicion);
            if (portales.size() > 1) {
                System.out.print(" ");
            }
            portales.remove(masCercano);
        }
    }
}
