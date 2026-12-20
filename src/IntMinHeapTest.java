// простые модульные тесты для IntMinHeap
public class IntMinHeapTest {
    static int passed = 0;
    static int failed = 0;

    public static void main(String[] args) {
        testEmptyHeap();
        testRemoveOrder();
        testDuplicates();
        testGrowth();
        testTags();

        System.out.println();
        System.out.println("пройдено: " + passed + ", провалено: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    // пустая куча: peek/removeMin кидают IllegalStateException
    static void testEmptyHeap() {
        IntMinHeap heap = new IntMinHeap();
        check(heap.isEmpty(), "новая куча пустая");
        check(heap.size() == 0, "размер новой кучи 0");
        check(throwsIllegalOnPeek(heap), "peek из пустой кидает IllegalStateException");
        check(throwsIllegalOnRemove(heap), "removeMin из пустой кидает IllegalStateException");
    }

    // элементы выходят в отсортированном порядке
    static void testRemoveOrder() {
        IntMinHeap heap = new IntMinHeap();
        int[] input = {5, 1, 9, 3, 7};
        for (int x : input) {
            heap.add(x);
        }

        int[] expected = {1, 3, 5, 7, 9};
        boolean inOrder = true;
        for (int e : expected) {
            if (heap.removeMin() != e) {
                inOrder = false;
            }
        }
        check(inOrder, "removeMin выдает элементы по возрастанию");
        check(heap.isEmpty(), "после снятия всех элементов куча пустая");
    }

    // дубликаты хранятся и выходят все
    static void testDuplicates() {
        IntMinHeap heap = new IntMinHeap();
        heap.add(2);
        heap.add(2);
        heap.add(1);

        check(heap.removeMin() == 1, "минимум из дублей");
        check(heap.removeMin() == 2, "первый дубликат");
        check(heap.removeMin() == 2, "второй дубликат");
        check(heap.isEmpty(), "дубликаты не теряются и не задваиваются");
    }

    // рост массива: добавляем больше начальной емкости
    static void testGrowth() {
        IntMinHeap heap = new IntMinHeap();
        for (int i = 100; i >= 1; i--) {
            heap.add(i);
        }

        check(heap.size() == 100, "размер после 100 вставок");
        boolean inOrder = true;
        for (int i = 1; i <= 100; i++) {
            if (heap.removeMin() != i) {
                inOrder = false;
            }
        }
        check(inOrder, "порядок верный после удвоения массива");
    }

    // метки ходят вместе со значениями
    static void testTags() {
        IntMinHeap heap = new IntMinHeap();
        heap.add(10, 2);
        heap.add(5, 1);

        check(heap.peek() == 5 && heap.peekTag() == 1, "метка минимума верная");
        heap.removeMin();
        check(heap.peek() == 10 && heap.peekTag() == 2, "метка оставшегося верная");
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

    static boolean throwsIllegalOnPeek(IntMinHeap heap) {
        try {
            heap.peek();
            return false;
        } catch (IllegalStateException e) {
            return true;
        }
    }

    static boolean throwsIllegalOnRemove(IntMinHeap heap) {
        try {
            heap.removeMin();
            return false;
        } catch (IllegalStateException e) {
            return true;
        }
    }
}
