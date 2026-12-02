/**
 * Quadratic probing: try h, h+1, h+4, h+9, ...
 * With a prime size and the table at most half full, a free slot is always found.
 * insert, search, delete: O(1) average, O(n) worst case.
 */

public class QuadraticProbing<T> extends OpenAddressingTable<T> implements HashTable<T> {

    // O(n)x
    public QuadraticProbing(int size) {
        super(size);
    }

    // O(1) once the key is hashed
    @Override
    protected int probe(String key, int i, int capacity) {
        // long arithmetic prevents i * i from overflowing
        return (int) ((HashUtils.hash(key, capacity) + (long) i * i) % capacity);
    }
}
