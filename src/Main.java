// Reemplaza el contenido (archivo nuevo) con la implementación solicitada
import java.text.Normalizer;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

public class Main {
    // Regex que separa por cualquier secuencia que no sea letra ni número (soporta Unicode)
    private static final Pattern SPLIT_PATTERN = Pattern.compile("[^\\p{L}\\p{N}]+");

    // Extrae el conjunto de palabras únicas (case-insensitive). Si normalizeAccents es true,
    // se eliminan los diacríticos (á -> a) para que "a" y "á" se consideren iguales.
    public static Set<String> extractUniqueWords(String text, boolean normalizeAccents) {
        Set<String> unique = new LinkedHashSet<>();
        if (text == null || text.isEmpty()) return unique;

        String[] tokens = SPLIT_PATTERN.split(text);
        for (String token : tokens) {
            if (token == null || token.isEmpty()) continue;
            String word = token.toLowerCase(Locale.ROOT);
            if (normalizeAccents) word = stripAccents(word);
            unique.add(word);
        }
        return unique;
    }

    // Cuenta las apariciones de cada palabra y devuelve un Map palabra -> conteo.
    public static Map<String, Integer> countWords(String text, boolean normalizeAccents) {
        Map<String, Integer> counts = new LinkedHashMap<>();
        if (text == null || text.isEmpty()) return counts;

        String[] tokens = SPLIT_PATTERN.split(text);
        for (String token : tokens) {
            if (token == null || token.isEmpty()) continue;
            String word = token.toLowerCase(Locale.ROOT);
            if (normalizeAccents) word = stripAccents(word);
            counts.put(word, counts.getOrDefault(word, 0) + 1);
        }
        return counts;
    }

    // Elimina diacríticos usando Normalizer
    private static String stripAccents(String input) {
        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD);
        return normalized.replaceAll("\\p{M}", "");
    }

    // Pequeña batería de pruebas en main.
    public static void main(String[] args) {
        String text1 = "Hola hola Mundo. Esto es una prueba, prueba: ¡Hola! ¿Mundo mundo?";
        String text2 = "Árbol árbol arbol; árbol, árbol.";
        String text3 = "123 123 números 45-67 and mix'ed tokens!";

        System.out.println("== Ejemplo 1 ==");
        runExample(text1, true);

        System.out.println("\n== Ejemplo 2 (acentos) ==");
        runExample(text2, true);
        System.out.println("(sin normalizar acentos)");
        runExample(text2, false);

        System.out.println("\n== Ejemplo 3 (números y símbolos) ==");
        runExample(text3, true);

        System.out.println("\n== Casos borde ==");
        runExample(null, true);
        runExample("", true);
    }

    private static void runExample(String text, boolean normalizeAccents) {
        System.out.println("Input: " + (text == null ? "null" : '"' + text + '"'));
        Set<String> unique = extractUniqueWords(text, normalizeAccents);
        Map<String, Integer> counts = countWords(text, normalizeAccents);
        System.out.println("Palabras únicas (orden conservación inserción): " + unique);
        System.out.println("Conteo por palabra:");
        if (counts.isEmpty()) {
            System.out.println("  (ninguna)");
        } else {
            counts.forEach((w, c) -> System.out.println("  " + w + " -> " + c));
        }
    }
}

