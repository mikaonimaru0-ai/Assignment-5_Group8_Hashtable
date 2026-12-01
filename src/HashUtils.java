public final class HashUtils {

    private HashUtils() { } // utility class, no instances
    public static int hash(String key, int tableSize) {
        long h = 0;
        for (int i = 0; i < key.length(); i++) {
            h = (h * 31 + key.charAt(i)) % tableSize;
        }
        return (int) h;
    }

    public static int hash2(String key, int prime) {
        long h = 7;
        for (int i = 0; i < key.length(); i++) {
            h = (h * 17 + key.charAt(i)) % prime;
        }
        return prime - (int) h; // 1..prime
    }

    public static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n < 4) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; (long) i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static int nextPrime(int n) {
        if (n <= 2) return 2;
        int p = (n % 2 == 0) ? n + 1 : n;
        while (!isPrime(p)) p += 2;
        return p;
    }

    public static int prevPrime(int n) {
        int p = n - 1;
        while (p > 2 && !isPrime(p)) p--;
        return Math.max(p, 2);
    }

    public static void checkKey(String key) {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Key must not be null or empty.");
        }
    }
}

}
