// хеш-таблица строк: массив корзин, коллизии - односвязные цепочки
public class StringHashTable {

    // узел цепочки: ключ, значение, ссылка на следующий
    private static class Node {
        String key;
        String value;
        Node next;

        Node(String key, String value, Node next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Node[] buckets;
    private int size;

    public StringHashTable() {
        buckets = new Node[8];
        size = 0;
    }

    // кладет пару ключ-значение; если ключ уже был - обновляет значение
    public void put(String key, String value) {
        int index = index(key, buckets.length);

        Node current = buckets[index];
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value; // обновление, размер не растет
                return;
            }
            current = current.next;
        }

        // новый ключ вставляем в голову цепочки
        buckets[index] = new Node(key, value, buckets[index]);
        size++;

        // load factor больше 0.75 - удваиваем таблицу
        if (size > buckets.length * 0.75) {
            resize();
        }
    }

    // значение по ключу или null, если такого нет
    public String get(String key) {
        Node current = buckets[index(key, buckets.length)];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public boolean containsKey(String key) {
        return get(key) != null;
    }

    // удаляет ключ, возвращает true если он был
    public boolean remove(String key) {
        int index = index(key, buckets.length);
        Node current = buckets[index];
        Node prev = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    buckets[index] = current.next; // удаляем голову цепочки
                } else {
                    prev.next = current.next; // перекидываем ссылку через удаляемый
                }
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

    private int index(String key, int capacity) {
        return Math.floorMod(key.hashCode(), capacity);
    }

    // удваиваем массив и перераспределяем записи по новым корзинам
    private void resize() {
        Node[] oldBuckets = buckets;
        buckets = new Node[oldBuckets.length * 2];
        size = 0;

        for (int i = 0; i < oldBuckets.length; i++) {
            Node current = oldBuckets[i];
            while (current != null) {
                put(current.key, current.value);
                current = current.next;
            }
        }
    }
}
