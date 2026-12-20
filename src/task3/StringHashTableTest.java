// простые модульные тесты для StringHashTable
public class StringHashTableTest {
    static int passed = 0;
    static int failed = 0;

    public static void main(String[] args) {
        testPutGet();
        testUpdateKey();
        testCollision();
        testRemoveFromChain();
        testMissingKey();
        testResize();

        System.out.println();
        System.out.println("пройдено: " + passed + ", провалено: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    // базовая работа: положили - нашли
    static void testPutGet() {
        StringHashTable table = new StringHashTable();
        table.put("apple", "red");

        check("red".equals(table.get("apple")), "get возвращает значение");
        check(table.containsKey("apple"), "containsKey для существующего");
        check(table.size() == 1, "размер после одного put");
    }

    // повторный put обновляет значение, размер не растет
    static void testUpdateKey() {
        StringHashTable table = new StringHashTable();
        table.put("apple", "red");
        table.put("apple", "green");

        check("green".equals(table.get("apple")), "значение обновилось");
        check(table.size() == 1, "размер не вырос при обновлении");
    }

    // коллизия: у "FB" и "Ea" одинаковый hashCode (2236)
    static void testCollision() {
        StringHashTable table = new StringHashTable();
        table.put("FB", "first");
        table.put("Ea", "second");

        check("first".equals(table.get("FB")), "первый ключ коллизии читается");
        check("second".equals(table.get("Ea")), "второй ключ коллизии читается");
        check(table.size() == 2, "оба ключа в одной корзине");
    }

    // удаление первого, среднего и последнего узла цепочки
    // "d", "FB", "Ea" попадают в одну корзину (индекс 4 при емкости 8)
    static void testRemoveFromChain() {
        StringHashTable table = new StringHashTable();
        table.put("FB", "1");
        table.put("Ea", "2");
        table.put("d", "3"); // голова цепочки

        check(table.remove("Ea"), "удаление среднего узла");
        check("3".equals(table.get("d")), "голова на месте после удаления среднего");
        check("1".equals(table.get("FB")), "хвост на месте после удаления среднего");

        check(table.remove("d"), "удаление головы цепочки");
        check("1".equals(table.get("FB")), "хвост на месте после удаления головы");

        check(table.remove("FB"), "удаление последнего узла");
        check(table.size() == 0, "цепочка пустая");
        check(!table.containsKey("d"), "удаленные ключи не находятся");
    }

    // операции с отсутствующим ключом
    static void testMissingKey() {
        StringHashTable table = new StringHashTable();

        check(table.get("ghost") == null, "get отсутствующего - null");
        check(!table.containsKey("ghost"), "containsKey отсутствующего - false");
        check(!table.remove("ghost"), "remove отсутствующего - false");
        check(table.size() == 0, "размер не изменился");
    }

    // расширение: load factor > 0.75, таблица удваивается
    static void testResize() {
        StringHashTable table = new StringHashTable();
        for (int i = 0; i < 20; i++) {
            table.put("key" + i, "value" + i);
        }

        check(table.size() == 20, "размер после 20 вставок");

        boolean allFound = true;
        for (int i = 0; i < 20; i++) {
            if (!("value" + i).equals(table.get("key" + i))) {
                allFound = false;
            }
        }
        check(allFound, "все ключи находятся после удвоения таблицы");
    }

    static void check(boolean condition, String name) {
        if (condition) {
            System.out.println("OK   " + name);
            passed++;
        } else {
            System.out.println("FAIL " + name);
            failed++;
        }
    }
}
