import java.util.HashMap;
import java.util.Scanner;

public class Ej4_PaisCapital {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> paisesCapitales = new HashMap<>();
        paisesCapitales.put("España", "Madrid");
        paisesCapitales.put("Francia", "París");
        paisesCapitales.put("Alemania", "Berlín");
        paisesCapitales.put("Italia", "Roma");
        paisesCapitales.put("Portugal", "Lisboa");
        paisesCapitales.put("Reino Unido", "Londres");

        System.out.println("Introduce un país europeo: ");
        String pais = sc.nextLine();
        if (paisesCapitales.containsKey(pais)) {
            System.out.println("La capital de " + pais + " es " + paisesCapitales.get(pais));
        }else {
            System.out.println("El país no se encuentra en la lista");
        }

    }
}
