/**
 * Double hashing: a second hash function sets the step size,
 * so slot = (h1 + i * h2) % capacity.
 * insert, search, delete: O(1) average, O(n) worst case.
 */
public class DoubleHashing<T> extends OpenAddressingTable<T> implements HashTable<T> {

    // Largest prime below the capacity, cached so it is not recomputed each probe
    private int stepPrime;
    private int primeCapacity; // capacity that stepPrime was computed for

    // O(n)
    public DoubleHashing(int size) {
        super(size);
    }

    // O(1) once the key is hashed
    @Override
    protected int probe(String key, int i, int capacity) {
        long start = HashUtils.hash(key, capacity);
        return (int) ((start + (long) i * secondHash(key, capacity)) % capacity);
    }

    // h2(k) = q - (k mod q): always between 1 and q, so never zero
    private int secondHash(String key, int capacity) {
        if (capacity != primeCapacity) { // only true after a resize
            stepPrime = capacity - 1;
            while (!HashUtils.isPrime(stepPrime)) {
                stepPrime--;
            }
            primeCapacity = capacity;
        }
        return stepPrime - HashUtils.hash(key, stepPrime);
    }
}
