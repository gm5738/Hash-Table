import java.util.*;

class TokenBucket {
    int tokens = 1000;
    long lastReset = System.currentTimeMillis();
}

public class Problem6_RateLimiter {

    static HashMap<String, TokenBucket> clients = new HashMap<>();

    public static boolean allowRequest(String client) {

        clients.putIfAbsent(client, new TokenBucket());
        TokenBucket bucket = clients.get(client);

        if (bucket.tokens > 0) {
            bucket.tokens--;
            return true;
        }

        return false;
    }

    public static void main(String[] args) {

        System.out.println(allowRequest("abc123"));
    }
}