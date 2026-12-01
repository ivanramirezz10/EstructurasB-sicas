import java.util.HashMap;

public class Ej7_Terminacion_Sorteo {
    public static void main(String[] args) {
        String[] boletos = {"00004", "03847", "39804"};
        HashMap<Integer, Integer> terminaciones = new HashMap<>();
        for (String boleto : boletos) {
            int ultimoDigito = Character.getNumericValue(boleto.charAt(boleto.length() - 1));
            if (terminaciones.containsKey(ultimoDigito)) {
                terminaciones.put(ultimoDigito, terminaciones.get(ultimoDigito) + 1);
            } else {
                terminaciones.put(ultimoDigito, 1);
            }
        }
        System.out.println(terminaciones);
    }
}

