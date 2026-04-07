import java.util.*;

public class Problem10_MultiLevelCache {

    static LinkedHashMap<String, String> L1 =
            new LinkedHashMap<>(10000, 0.75f, true);

    static HashMap<String, String> L2 = new HashMap<>();
    static HashMap<String, String> L3 = new HashMap<>();

    static String getVideo(String id) {

        if (L1.containsKey(id))
            return "L1 HIT";

        if (L2.containsKey(id)) {

            L1.put(id, L2.get(id));
            return "L2 HIT";
        }

        if (L3.containsKey(id)) {

            L2.put(id, L3.get(id));
            return "L3 HIT";
        }

        return "NOT FOUND";
    }

    public static void main(String[] args) {

        L3.put("video1", "data");

        System.out.println(getVideo("video1"));
        System.out.println(getVideo("video1"));
    }
}