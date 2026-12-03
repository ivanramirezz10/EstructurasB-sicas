import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Ej10_Anagramas {
    private static final String FILE_PATH = "files/spanish-dict.txt";
    public static void main(String[] args) throws IOException {
        System.out.println(Anagrams(8));
    }
    public static String Anagrams(int minGroupSize) throws IOException {
        Map<String, List<String>> anagramGroups = loadAnagrams(FILE_PATH);
        return formatAnagrams(anagramGroups, minGroupSize);
    }
    private static Map<String, List<String>> loadAnagrams(String filePath) throws IOException {
        Map<String, List<String>> groups = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String key = alphabetize(line);
                groups.computeIfAbsent(key, k -> new ArrayList<>()).add(line);
            }
        }
        return groups;
    }
    private static String formatAnagrams(Map<String, List<String>> groups, int minGroupSize) {
        StringBuilder result = new StringBuilder();
        for (List<String> words : groups.values()) {
            if (words.size() >= minGroupSize) {
                result.append(words.size())
                        .append(": ")
                        .append(words)
                        .append(System.lineSeparator());
            }
        }
        return result.toString();
    }
    private static String alphabetize(String s) {
        char[] a = s.toCharArray();
        Arrays.sort(a);
        return new String(a);
    }
}
