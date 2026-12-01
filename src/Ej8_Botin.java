import java.util.ArrayList;
import java.util.HashMap;

public class Ej8_Botin {
    public static HashMap<Integer, ArrayList<Integer>> repartirBotin(int participantes, int[] billetes) {
        HashMap<Integer, ArrayList<Integer>> botin = new HashMap<>();
        for (int i = 0; i < participantes; i++) {
            botin.put(i, new ArrayList<>());
        }
        for (int i = 0; i < billetes.length; i++) {
            int participante = i % participantes;
            botin.get(participante).add(billetes[i]);
        }
        return botin;
    }
    public static void main(String[] args) {
        int participantes = 3;
        int[] billetes = {50, 20, 100, 200, 500, 10, 50};
        HashMap<Integer, ArrayList<Integer>> resultado = repartirBotin(participantes, billetes);
        System.out.println(resultado);
    }
}

