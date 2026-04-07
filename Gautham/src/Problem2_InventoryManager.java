import java.util.*;

public class Problem2_InventoryManager {

    static HashMap<String, Integer> stock = new HashMap<>();
    static LinkedHashMap<String, Queue<Integer>> waitingList = new LinkedHashMap<>();

    public static synchronized String purchaseItem(String productId, int userId) {

        int count = stock.getOrDefault(productId, 0);

        if (count > 0) {
            stock.put(productId, count - 1);
            return "Success. Remaining: " + (count - 1);
        } else {
            waitingList.putIfAbsent(productId, new LinkedList<>());
            waitingList.get(productId).add(userId);
            return "Added to waiting list";
        }
    }

    public static void main(String[] args) {

        stock.put("IPHONE15", 2);

        System.out.println(purchaseItem("IPHONE15", 101));
        System.out.println(purchaseItem("IPHONE15", 102));
        System.out.println(purchaseItem("IPHONE15", 103));
    }
}