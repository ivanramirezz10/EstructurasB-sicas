import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Ej11_CountCountries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un país: ");
        String pais = sc.nextLine();
        int cantidad = contarAlumnos("alumnos.csv", pais);
        System.out.println("Alumnos de " + pais + ": " + cantidad);
    }
    public static int contarAlumnos(String fichero, String pais){
        Map<String, Integer> paises = new HashMap<>();
        try{
            BufferedReader br = new BufferedReader(new FileReader(fichero));
            String linea;
            while ((linea = br.readLine()) != null){
                String[] datos = linea.split(",");
                if(datos.length >= 7){
                    String paisAlumno = datos[6].trim();
                    if(!paisAlumno.equalsIgnoreCase("pais") && !paisAlumno.equalsIgnoreCase("pais")){
                        paises.put(paisAlumno, paises.getOrDefault(paisAlumno, 0) + 1);
                    }
                }
            }
            br.close();
        }catch (IOException e){
            System.out.println("Error al leer el ficehero");
        }
        return paises.getOrDefault(pais, 0);
    }
}
