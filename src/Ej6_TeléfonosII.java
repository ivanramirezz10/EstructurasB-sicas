
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Collections;
public class Ej6_TeléfonosII {
    public static void main(String[] args) {
        ArrayList<String> votos = new ArrayList<>(List.of(
                "Laura", "pablo", " LAURA", "Iván",
                "Pablo ", "laura", "iván", "Nerea",
                "pablo", "Laura"
        ));
        HashMap<String, Integer> resultados = new HashMap<>();
        for (String voto : votos) {
            String nombre = voto.trim().toLowerCase();
            resultados.put(nombre, resultados.getOrDefault(nombre, 0) + 1);
        }
        ArrayList<String> candidatos =
                new ArrayList<>(resultados.keySet());
        Collections.sort(candidatos, (a, b) -> resultados.get(b) - resultados.get(a));
        System.out.println("RESULTADOS DE LAS ELECCIONES:");
        for (String candidato : candidatos) {
            System.out.println(
                    candidato + ": " + resultados.get(candidato) + " votos"
            );
        }

        int votosMaximos = resultados.get(candidatos.get(0));
        ArrayList<String> ganadores = new ArrayList<>();

        for (String candidato : candidatos) {
            if (resultados.get(candidato) == votosMaximos) {
                ganadores.add(candidato);
            }
        }
        System.out.println();
        if (ganadores.size() > 1) {
            System.out.println("Hay un empate entre: " + ganadores);
        } else {
            System.out.println("El ganador es: " + ganadores.get(0));
        }
    }
}

