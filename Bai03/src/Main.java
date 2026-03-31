import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String text = "Java is great. I love Java! Is Java hard? No, Java is fun.";

        String newText = text.replaceAll("[^a-zA-Z]", "     ").toLowerCase();
        String[] words = newText.split("\\s+");
        
        Map <String, Integer> wordCounts = new HashMap<>();

        for (String word : words){
            if (word.isEmpty()) continue;

            if (!wordCounts.containsKey(word)) wordCounts.put(word, 1);
            else{
                int oldValue = wordCounts.get(word);
                wordCounts.put(word, oldValue + 1);
            }
        }

        List<Map.Entry<String, Integer>> entries = new ArrayList<>(wordCounts.entrySet());
        entries.sort((entries1, entries2) -> entries2.getValue().compareTo(entries1.getValue()));

        if (!entries.isEmpty()) {
            System.out.println("Top word: " + entries.get(0).getKey() + "(" + entries.get(0).getValue() + ")");
            System.out.println("Unique words: ");

            for (Map.Entry<String,Integer> entry: entries){
                if (entry.getValue().equals(1))
                    System.out.println(entry.getKey());
            }
        }
    }
}
