/**
 * One key/value pair stored in a hash table (a "labelled box").
 *
 * @param <T> type of the stored value
 */
public class Entry<T> {
    private final String key;
    private T value;

    public Entry(String key, T value) {
        this.key = key;
        this.value = value;
    }

    public String getKey() {
        return key;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "(" + key + " -> " + value + ")";
    }
}
