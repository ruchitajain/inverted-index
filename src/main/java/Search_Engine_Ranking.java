import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//addDocument(docId, content)
//search(query)
public class Search_Engine_Ranking {
    Map<String, Map<Integer,Integer>> invertedIndex = new HashMap<>();

    void addDocument(int docId, String content){
        Map<String,Integer> wordFreq =  contentToWords(content);
        for (Map.Entry<String,Integer> entry :  wordFreq.entrySet()){
            String word = entry.getKey();
            int freq = entry.getValue();
            invertedIndex.computeIfAbsent(word,k->new HashMap<>()).put(docId,freq);
        }
    }

    Map<String,Integer> contentToWords(String content){
        String[] words = content.toLowerCase().split("\\s+");
        Map<String,Integer> wordsToFreq = new HashMap<>();
        for (String word : words){
            wordsToFreq.put(word,wordsToFreq.getOrDefault(word,0)+1);
        }
        return wordsToFreq;
    }

    List<Integer> search(String query){
        Map<Integer,Integer> scoreMap = new HashMap<>();
        String[] words = query.toLowerCase().split("\\s+");
        for (String word: words){
            Map<Integer,Integer> integerIntegerMap = invertedIndex.get(word);
            for (Map.Entry<Integer,Integer> entry : integerIntegerMap.entrySet()){
                scoreMap.put(entry.getKey(),scoreMap.getOrDefault(entry.getKey(),0)+entry.getValue());
            }
        }
        List<Map.Entry<Integer,Integer>> result = new ArrayList<>(scoreMap.entrySet());
        result.sort((a,b)-> {
            return b.getValue()-a.getValue();
        });

        return result.stream().map(entry -> entry.getKey()).toList();
    }

    public static void main(String[] args) {

        Search_Engine_Ranking engine = new Search_Engine_Ranking();

        engine.addDocument(
                1,
                "razorpay payment success payment"
        );

        engine.addDocument(
                2,
                "payment failed due to bank"
        );

        engine.addDocument(
                3,
                "razorpay success settlement"
        );

        engine.addDocument(
                4,
                "payment success success"
        );

        List<Integer> result =
                engine.search("payment success");

        System.out.println(result);
    }
}
