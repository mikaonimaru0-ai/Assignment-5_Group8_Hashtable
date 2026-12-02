/**
 * Abstract parent class for open addressing hash tables.
 * Shared by LinearProbing, QuadraticProbing, and DoubleHashing.
 *
 * @param <T> type of values stored in the hash table
 */
public abstract class OpenAddressingTable<T> implements HashTable<T> {

    protected UnorderedArray<Entry<T>> table;
    protected int tableSize;
    protected int usedSlots;

    // A null key marks a slot that has been deleted.
    private static final Entry<?> DELETED = new Entry<>(null, null);

    /**
     * Creates a hash table with a prime number of slots.
     */
    public OpenAddressingTable(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Size cannot be negative.");
        }

        tableSize = HashUtils.nextPrime(Math.max(2, size));
        table = new UnorderedArray<>(tableSize);
        usedSlots = 0;
    }

    /**
     * Each child class provides its own probing formula.
     */
    protected abstract int probe(String key, int hash, int i);

    private boolean isDeleted(Entry<T> entry) {
        return entry != null && entry.getKey() == null;
    }

    /**
     * Finds the index of an existing key.
     * Returns -1 if the key does not exist.
     */
    protected int findIndex(String key) {
        HashUtils.checkKey(key);

        int hash = HashUtils.hash(key, tableSize);

        for (int i = 0; i < tableSize; i++) {
            int index = Math.floorMod(probe(key, hash, i), tableSize);
            Entry<T> entry = table.get(index);

            // A never-used empty slot means the key cannot be further along.
            if (entry == null) {
                return -1;
            }

            // A deleted slot must not stop the search.
            if (isDeleted(entry)) {
                continue;
            }

            if (entry.getKey().equals(key)) {
                return index;
            }
        }

        return -1;
    }

    /**
     * Finds an available slot, preferring the first deleted slot.
     */
    protected int place(String key) {
        int hash = HashUtils.hash(key, tableSize);
        int firstDeleted = -1;

        for (int i = 0; i < tableSize; i++) {
            int index = Math.floorMod(probe(key, hash, i), tableSize);
            Entry<T> entry = table.get(index);

            if (entry == null) {
                return firstDeleted != -1 ? firstDeleted : index;
            }

            if (isDeleted(entry) && firstDeleted == -1) {
                firstDeleted = index;
            }
        }

        return firstDeleted;
    }

    /**
     * Inserts a key/value pair, or updates the value if the key exists.
     */
    @Override
    public void insert(String key, T value) {
        HashUtils.checkKey(key);

        if (value == null) {
            throw new IllegalArgumentException("Value cannot be null.");
        }

        int existingIndex = findIndex(key);
        if (existingIndex != -1) {
            table.get(existingIndex).setValue(value);
            return;
        }

        // Rebuild before inserting when half or more of all slots are occupied
        // or have been used, so probing has room to work.
        if (usedSlots * 2 >= tableSize) {
            rehash();
        }

        int index = place(key);
        if (index == -1) {
            rehash();
            index = place(key);
        }

        if (index == -1) {
            throw new IllegalStateException("Unable to find an available slot.");
        }

        if (table.get(index) == null) {
            usedSlots++;
        }

        table.set(index, new Entry<>(key, value));
    }

    /**
     * Searches for a key and prints its value.
     */
    @Override
    public void search(String key) {
        HashUtils.checkKey(key);

        int index = findIndex(key);
        if (index == -1) {
            System.out.println("Key not found: " + key);
        } else {
            System.out.println("Key found: " + table.get(index));
        }
    }

    /**
     * Deletes a key by marking its slot as deleted.
     */
    @Override
    @SuppressWarnings("unchecked")
    public void delete(String key) {
        HashUtils.checkKey(key);

        int index = findIndex(key);
        if (index == -1) {
            System.out.println("Key not found: " + key);
            return;
        }

        table.set(index, (Entry<T>) DELETED);
        System.out.println("Key deleted: " + key);
    }

    /**
     * Creates a larger table and moves all valid entries.
     */
    protected void rehash() {
        UnorderedArray<Entry<T>> oldTable = table;
        int oldSize = tableSize;

        tableSize = HashUtils.nextPrime(oldSize * 2 + 1);
        table = new UnorderedArray<>(tableSize);
        usedSlots = 0;

        for (int i = 0; i < oldSize; i++) {
            Entry<T> entry = oldTable.get(i);

            if (entry != null && !isDeleted(entry)) {
                int index = place(entry.getKey());
                table.set(index, entry);
                usedSlots++;
            }
        }
    }

    /**
     * Returns a printable view of every slot in the table.
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append("Hash Table (size = ")
                .append(tableSize)
                .append(")\n");

        for (int i = 0; i < tableSize; i++) {
            Entry<T> entry = table.get(i);
            result.append(i).append(": ");

            if (entry == null) {
                result.append("Empty");
            } else if (isDeleted(entry)) {
                result.append("Deleted");
            } else {
                result.append(entry);
            }

            result.append("\n");
        }

        return result.toString();
    }
}
