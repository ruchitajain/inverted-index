import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SearchEnginePos {
    Map<String , Map<Integer, List<Integer>>> posMap = new HashMap<>();
    void addDocument(int docId, String content){
        String[] words = content.split("\\s+");
        for (int i=0; i< words.length; i++){
            posMap.computeIfAbsent(words[i],k->new HashMap<>())
                    .computeIfAbsent(docId,k-> new ArrayList<>()).add(i);
        }
    }
    List<Integer> search(String query){
        String[] words = query.split("\\s+");
        if (!posMap.containsKey(words[0])){
            return List.of();
        }
        Map<Integer, List<Integer>> docPosMap = posMap.get(words[0]);
        List<Integer> result = new ArrayList<>();
        for (Map.Entry<Integer, List<Integer>> entry : docPosMap.entrySet()){
           int docId= entry.getKey();
            List<Integer> pos = entry.getValue();

            for (int startPos : pos){
                boolean match = true;
                for (int i=1; i<words.length; i++){
                    String currectWord = words[i];
                    Map<Integer, List<Integer>> currWordPos = posMap.get(currectWord);
                    if (currWordPos.get(docId)==null || !currWordPos.get(docId).contains(startPos+i) ){
                        match=false;
                        break;
                    }
                }
                if (match){
                    result.add(docId);
                    break;
                }
            }
        }
        return result;
    }
    public static void main(String[] args) {

        SearchEnginePos engine = new SearchEnginePos();

        engine.addDocument(1, "razorpay payment success");
        engine.addDocument(2, "payment failed success");
        engine.addDocument(3, "payment success completed");
        engine.addDocument(4, "success payment");
        engine.addDocument(5, "payment success payment success");

        System.out.println(engine.search("payment success"));
        System.out.println(engine.search("success payment"));
        System.out.println(engine.search("failed success"));
    }
}
