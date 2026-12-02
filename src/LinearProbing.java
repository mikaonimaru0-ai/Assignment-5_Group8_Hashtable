/**
 * Hash table implementation using Linear Probing.
 *
 * Linear probing checks the next slot when a collision occurs.
 * Formula: (hash + i) % tableSize
 *
 * @param <T> type of values stored in the hash table
 */
public class LinearProbing<T> extends OpenAddressingTable<T> {

    /**
     * Creates a linear probing hash table.
     */
    public LinearProbing(int size) {
        super(size);
    }

    /**
     * Calculates the next position using linear probing.
     */
    @Override
    protected int probe(String key, int hash, int i) {
        return (int) (((long) hash + i) % tableSize);
    }
}
