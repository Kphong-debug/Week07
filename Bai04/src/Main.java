import java.util.HashMap;
import java.util.Map;

class WordCounter{

    Map<String, Integer> wordCounts = new HashMap<>();

    public void analyze(String text){
        String newText = text.replaceAll("[^a-zA-Z]", "     ").toLowerCase();
        String[] words = newText.split("\\s+");

        for (String word : words){
            if (word.isEmpty()) continue;

            if (!wordCounts.containsKey(word)) wordCounts.put(word, 1);
            else{
                int oldValue = wordCounts.get(word);
                wordCounts.put(word, oldValue + 1);
            }
        }
    }

    public void displayResult(){
        String maxKey = "";
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : wordCounts.entrySet()){
            String word = entry.getKey();
            int count = entry.getValue();

            if (count > maxCount){
                maxCount = count;
                maxKey = word;
            }
        }

        System.out.println("Key word: " + maxKey);
    }
}
public class Main {
    public static void main(String[] args) {
        String text = "Hello world. This is a java program. Hello java, hello world.";

        WordCounter counter = new WordCounter();
        counter.analyze(text);
        counter.displayResult();
    }
}
