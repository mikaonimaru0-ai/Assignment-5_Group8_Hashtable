/**
 * @param <T> 
 */
public class SeperateChaining<T> implements HashTable<T> {

    private UnorderedArray<UnorderedArray<Entry<T>>> buckets;
    private int itemCount;

    /** Creates a table with at least the requested number of buckets. */
    public SeperateChaining(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Size cannot be negative");
        }

        int capacity = HashUtils.nextPrime(Math.max(2, size));
        buckets = new UnorderedArray<>(capacity);
        for (int i = 0; i < capacity; i++) {
            buckets.set(i, new UnorderedArray<>(0));
        }
    }

    /** Inserts a key/value pair or updates the value for an existing key. */
    @Override
    public void insert(String key, T value) {
        HashUtils.checkKey(key);

        Entry<T> existing = findEntry(key);
        if (existing != null) {
            existing.setValue(value);
            return;
        }

        if (itemCount + 1 > buckets.size()) {
            rehash(HashUtils.nextPrime(buckets.size() * 2));
        }

        addToChain(key, value);
        itemCount++;
    }

    /** Prints the value associated with the key, or a not-found message. */
    @Override
    public void search(String key) {
        HashUtils.checkKey(key);
        Entry<T> entry = findEntry(key);
        if (entry == null) {
            System.out.println(key + " not found");
        } else {
            System.out.println(key + " found: " + entry.getValue());
        }
    }

    /** Removes the key/value pair if it exists. */
    @Override
    public void delete(String key) {
        HashUtils.checkKey(key);
        int index = HashUtils.hash(key, buckets.size());
        UnorderedArray<Entry<T>> chain = buckets.get(index);

        for (int i = 0; i < chain.size(); i++) {
            Entry<T> entry = chain.get(i);
            if (entry != null && entry.getKey().equals(key)) {
                chain.delete(entry);
                itemCount--;
                return;
            }
        }

        System.out.println(key + " not found");
    }

    /** Returns a printable view of every bucket and its chain. */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < buckets.size(); i++) {
            if (i > 0) {
                result.append(System.lineSeparator());
            }
            result.append(i).append(": ");
            UnorderedArray<Entry<T>> chain = buckets.get(i);
            boolean first = true;
            for (int j = 0; j < chain.size(); j++) {
                Entry<T> entry = chain.get(j);
                if (entry != null) {
                    if (!first) {
                        result.append(" -> ");
                    }
                    result.append(entry);
                    first = false;
                }
            }
            if (first) {
                result.append("empty");
            }
        }
        return result.toString();
    }

    /** Returns the matching entry in its chain, or null when absent. */
    private Entry<T> findEntry(String key) {
        int index = HashUtils.hash(key, buckets.size());
        UnorderedArray<Entry<T>> chain = buckets.get(index);
        for (int i = 0; i < chain.size(); i++) {
            Entry<T> entry = chain.get(i);
            if (entry != null && entry.getKey().equals(key)) {
                return entry;
            }
        }
        return null;
    }

    /** Adds a new entry to the bucket selected by the key's hash. */
    private void addToChain(String key, T value) {
        int index = HashUtils.hash(key, buckets.size());
        buckets.get(index).insert(new Entry<>(key, value));
    }

    /** Rebuilds all chains using a larger bucket array. */
    private void rehash(int newCapacity) {
        UnorderedArray<UnorderedArray<Entry<T>>> oldBuckets = buckets;
        buckets = new UnorderedArray<>(newCapacity);
        for (int i = 0; i < newCapacity; i++) {
            buckets.set(i, new UnorderedArray<>(0));
        }

        for (int i = 0; i < oldBuckets.size(); i++) {
            UnorderedArray<Entry<T>> chain = oldBuckets.get(i);
            for (int j = 0; j < chain.size(); j++) {
                Entry<T> entry = chain.get(j);
                if (entry != null) {
                    addToChain(entry.getKey(), entry.getValue());
                }
            }
        }
    }
}
