// минимальная куча на динамическом массиве
// вместе со значением можно хранить метку (например, номер списка)
public class IntMinHeap {
    private int[] values;
    private int[] tags;
    private int size;

    public IntMinHeap() {
        values = new int[8];
        tags = new int[8];
        size = 0;
    }

    public void add(int value) {
        add(value, -1);
    }

    // кладем элемент в конец и просеиваем вверх
    public void add(int value, int tag) {
        ensureCapacity();
        values[size] = value;
        tags[size] = tag;
        size++;
        siftUp(size - 1);
    }

    // минимум всегда в корне
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("куча пустая");
        }
        return values[0];
    }

    public int peekTag() {
        if (isEmpty()) {
            throw new IllegalStateException("куча пустая");
        }
        return tags[0];
    }

    // снимаем минимум: на его место ставим последний и просеиваем вниз
    public int removeMin() {
        if (isEmpty()) {
            throw new IllegalStateException("куча пустая");
        }
        int min = values[0];
        size--;
        values[0] = values[size];
        tags[0] = tags[size];
        if (size > 0) {
            siftDown(0);
        }
        return min;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // поднимаем элемент, пока он меньше родителя
    private void siftUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (values[i] >= values[parent]) {
                break;
            }
            swap(i, parent);
            i = parent;
        }
    }

    // опускаем элемент, пока он больше кого-то из детей
    private void siftDown(int i) {
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;

            if (left < size && values[left] < values[smallest]) {
                smallest = left;
            }
            if (right < size && values[right] < values[smallest]) {
                smallest = right;
            }
            if (smallest == i) {
                break;
            }
            swap(i, smallest);
            i = smallest;
        }
    }

    private void swap(int a, int b) {
        int tempValue = values[a];
        values[a] = values[b];
        values[b] = tempValue;

        int tempTag = tags[a];
        tags[a] = tags[b];
        tags[b] = tempTag;
    }

    // динамический массив: место кончилось - удваиваем и копируем
    private void ensureCapacity() {
        if (size == values.length) {
            int[] newValues = new int[values.length * 2];
            int[] newTags = new int[tags.length * 2];
            for (int i = 0; i < size; i++) {
                newValues[i] = values[i];
                newTags[i] = tags[i];
            }
            values = newValues;
            tags = newTags;
        }
    }
}
