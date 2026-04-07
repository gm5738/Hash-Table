import java.util.*;

public class Problem4_PlagiarismDetector {

    static HashMap<String, Set<String>> ngramMap = new HashMap<>();

    static List<String> getNGrams(String text, int n) {

        String[] words = text.split(" ");
        List<String> list = new ArrayList<>();

        for (int i = 0; i <= words.length - n; i++) {
            String gram = String.join(" ",
                    Arrays.copyOfRange(words, i, i + n));
            list.add(gram);
        }

        return list;
    }

    public static void addDocument(String id, String text) {

        for (String gram : getNGrams(text, 3)) {

            ngramMap.putIfAbsent(gram, new HashSet<>());
            ngramMap.get(gram).add(id);
        }
    }

    public static void main(String[] args) {

        addDocument("doc1", "java is very powerful language");
        addDocument("doc2", "java is very useful language");

        System.out.println(ngramMap);
    }
}