import java.util.*;

public class BooleanSearchEngine {
    Map<String, Set<Integer>> index = new HashMap<>();
    void addDocument(int docId, String content) {
        String [] words = content.toLowerCase().split("\\s+");
        for (String word: words){
            index.computeIfAbsent(word,k->new HashSet<>()).add(docId);
        }
    }

    List<Integer> search(String query){
        query = query.toLowerCase();
        if (query.contains(" and ")){
            return andSearch(query.split("\\s+and\\s+"));
        }else if (query.contains(" or ")){
            return orSearch(query.split("\\s+or\\s+"));
        }else if (index.containsKey(query)){
            return new ArrayList<>(index.get(query));
        }else return Collections.emptyList();
    }

    List<Integer> andSearch(String[] queryWords){
        Set<Integer> result  = new HashSet<>(index.getOrDefault(queryWords[0], new HashSet<>()));
        for (int i=1; i<queryWords.length; i++){
            result.retainAll(index.getOrDefault(queryWords[i],new HashSet<>()));
        }
        List<Integer> res = new ArrayList<>(result);
        Collections.sort(res);
        return res;
    }

    List<Integer> orSearch(String[] queryWords){
        Set<Integer> result  = new HashSet<>();
        for (int i=0; i<queryWords.length; i++){
            result.addAll(index.getOrDefault(queryWords[i],new HashSet<>()));
        }
        List<Integer> res = new ArrayList<>(result);
        Collections.sort(res);
        return res;
    }

    public static void main(String[] args) {

        BooleanSearchEngine engine = new BooleanSearchEngine();

        engine.addDocument(1, "razorpay payment success");
        engine.addDocument(2, "payment failed bank");
        engine.addDocument(3, "success settlement");
        engine.addDocument(4, "payment success refund");

        System.out.println(engine.search("payment AND success"));
        System.out.println(engine.search("payment OR failed"));
        System.out.println(engine.search("success"));
    }
}
