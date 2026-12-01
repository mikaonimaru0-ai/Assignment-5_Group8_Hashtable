
public class Main {

    static void runTests(String name, HashTable<Integer> t) {
        System.out.println("\n===== " + name + " =====");

        String[] keys = {"apple", "banana", "cherry", "date", "elder", "fig"};
        for (int i = 0; i < keys.length; i++) t.insert(keys[i], (i + 1) * 10);

        System.out.println("-- after inserts:");
        System.out.println(t);

        System.out.println("-- collision keys (\"Aa\" and \"BB\" hash the same):");
        t.insert("Aa", 111);
        t.insert("BB", 222);
        t.search("Aa");
        t.search("BB");

        System.out.println("-- duplicate insert should UPDATE apple to 999:");
        t.insert("apple", 999);
        t.search("apple");

        System.out.println("-- search missing key:");
        t.search("zebra");

        System.out.println("-- delete banana, then search it:");
        t.delete("banana");
        t.search("banana");

        System.out.println("-- keys after a deleted slot must still be found:");
        t.search("BB");
        t.search("fig");

        System.out.println("-- delete missing key:");
        t.delete("zebra");

        System.out.println("-- reinsert banana into freed slot:");
        t.insert("banana", 5);
        t.search("banana");

        System.out.println("-- bad key:");
        try {
            t.insert("", 1);
            System.out.println("FAIL: no exception");
        } catch (IllegalArgumentException e) {
            System.out.println("OK: " + e.getMessage());
        }

        System.out.println("-- final table:");
        System.out.println(t);
    }

    public static void main(String[] args) {
        int size = 11;
        runTests("LinearProbing", new LinearProbing<Integer>(size));
        runTests("QuadraticProbing", new QuadraticProbing<Integer>(size));
        runTests("DoubleHashing", new DoubleHashing<Integer>(size));
        runTests("SeperateChaining", new SeperateChaining<Integer>(size));

        // Stress: insert more keys than the table size
        System.out.println("\n===== Stress (30 keys, size 11) =====");
        HashTable<Integer> big = new SeperateChaining<Integer>(11);
        for (int i = 0; i < 30; i++) big.insert("key" + i, i);
        big.search("key29");
    }
}
