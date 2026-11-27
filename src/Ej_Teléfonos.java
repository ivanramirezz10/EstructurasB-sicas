import java.util.HashMap;
import java.util.Scanner;

public class Ej_Teléfonos {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        HashMap<String, String> agenda = new HashMap<>();
        agenda.put("Juan", "612345678");
        agenda.put("Maria", "623456789");
        agenda.put("Pedro", "634567890");
        agenda.put("Ana", "645678901");

        System.out.print("Introduce un contacto: ");
        String contacto = teclado.nextLine();
        if (agenda.containsKey(contacto)) {
            System.out.println("El teléfono de " + contacto + " es: "
                    + agenda.get(contacto));
        } else {
            System.out.println("El contacto no existe.");
        }
    }
}
