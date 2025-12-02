import java.util.*;
public class WordFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine().toLowerCase();

        String[] words = sentence.split(" ");
        Map<String, Integer> map = new LinkedHashMap<>();

        for (String w : words) {
            map.put(w, map.getOrDefault(w, 0) + 1);
        }

        // Print result
        for (String key : map.keySet()) {
            System.out.println(key + " - " + map.get(key));
        }
    }
}
