/**
 * Common contract for every hash table in this project.
 * Implemented by LinearProbing, QuadraticProbing, DoubleHashing, SeperateChaining.
 *
 * @param <T> type of the values stored in the table
 */
public interface HashTable<T> {

    /** Inserts the key/value pair. If the key already exists, its value is updated. */
    void insert(String key, T value);

    /** Looks up the key and prints whether it was found (and its value). */
    void search(String key);

    /** Removes the key from the table; prints a message if the key does not exist. */
    void delete(String key);

    /**
     * Returns a printable view of the table.
     * NOTE: the handout says "void toString()", but Java does not allow an
     * interface to declare toString() with a void return type (it clashes with
     * Object.toString()), so it returns String instead.
     */
    String toString();
}
