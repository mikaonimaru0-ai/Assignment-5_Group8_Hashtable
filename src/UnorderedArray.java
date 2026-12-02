public class UnorderedArray <E>{

        private Object[] arr;
        private int numItems;

        public UnorderedArray(int size) {
            if (size < 0) {
                throw new IllegalArgumentException(
                        "Size cannot be negative"
                );
            }

            arr = new Object[size];
            numItems = 0;
        }

        public void insert(E value) {

            if (value == null) {
                throw new IllegalArgumentException(
                        "Null values are not allowed"
                );
            }

            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == null) {
                    arr[i] = value;
                    numItems++;
                    return;
                }
            }

            resize(Math.max(1, arr.length * 2));

            arr[numItems] = value;
            numItems++;
        }

        public boolean delete(E value) {

            int index = find(value);

            if (index == -1) {
                return false;
            }

            for (int i = index; i < arr.length - 1; i++) {
                arr[i] = arr[i + 1];
            }

            arr[arr.length - 1] = null;
            numItems--;

            int next = 0;

            for (int i = 0; i < arr.length; i++) {
                if (arr[i] != null) {
                    arr[next] = arr[i];

                    if (next != i) {
                        arr[i] = null;
                    }

                    next++;
                }
            }

            return true;
        }

        public int find(E value) {

            if (value == null) {
                return -1;
            }

            for (int i = 0; i < arr.length; i++) {
                if (arr[i] != null && arr[i].equals(value)) {
                    return i;
                }
            }

            return -1;
        }

        @SuppressWarnings("unchecked")
        public E get(int index) {

            checkIndex(index);

            return (E) arr[index];
        }

        public void set(int index, E value) {

            checkIndex(index);

            if (arr[index] == null && value != null) {
                numItems++;
            } else if (arr[index] != null && value == null) {
                numItems--;
            }

            arr[index] = value;
        }

        public void resize(int newSize) {

            if (newSize < 0) {
                throw new IllegalArgumentException(
                        "Size cannot be negative"
                );
            }

            Object[] newArr = new Object[newSize];

            int limit = Math.min(arr.length, newSize);

            for (int i = 0; i < limit; i++) {
                newArr[i] = arr[i];
            }

            arr = newArr;

            numItems = 0;

            for (Object item : arr) {
                if (item != null) {
                    numItems++;
                }
            }
        }

        public int size() {
            return arr.length;
        }

        public int count() {
            return numItems;
        }

        private void checkIndex(int index) {

            if (index < 0 || index >= arr.length) {
                throw new IndexOutOfBoundsException(
                        "Index " + index + " is out of bounds"
                );
            }
        }
}
