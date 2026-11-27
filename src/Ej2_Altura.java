import java.util.ArrayList;
import java.util.Scanner;

public class Ej2_Altura {
    public static void main(String[] args) {
        ArrayList<Double> alturas = new ArrayList<>();
        int n = numeroAlumnos();
        leerAlturas(alturas, n);
        double media = calcularMedia(alturas);
        mostrarResultaos(alturas, media);
    }
    public static int numeroAlumnos() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el numero de alumnos: ");
        return sc.nextInt();
    }
    public static void leerAlturas(ArrayList<Double> alturas, int n) {
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < n; i++) {
            System.out.println("Altura del alumno " + (i + 1) + ": ");
            alturas.add(sc.nextDouble());
        }
    }
    public static double calcularMedia(ArrayList<Double> alturas) {
        double suma = 0;
        for(double altura : alturas) {
            suma += altura;
        }
        return alturas.isEmpty() ? 0 : suma / alturas.size();
    }
    public static int calcularAlumnosAlturaSuperior(ArrayList<Double> alturas, double media){
        int contador = 0;
        for(double altura : alturas){
            if(altura > media){
                contador++;
            }
        }
        return contador;
    }
    public static int calcularAlumnosAlturaInferior(ArrayList<Double> alturas, double media){
        int contador = 0;
        for(double altura : alturas){
            if(altura < media){
                contador++;
            }
        }
        return contador;
    }
    public static void mostrarResultaos(ArrayList<Double> alturas, double media) {
        System.out.println("\nAlturas introducidas: " + alturas);
        System.out.println("Altura media: " + media);
        System.out.println("Alumnos más altos que la media: " + calcularAlumnosAlturaSuperior(alturas, media));
        System.out.println("Alumnos más bajos que la media: " + calcularAlumnosAlturaInferior(alturas, media));
    }
}
