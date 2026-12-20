import java.util.Scanner;

// слияние n отсортированных списков через собственную кучу
// ввод: число списков n, затем для каждого списка строка "длина элементы"
// вывод: все элементы одной строкой в отсортированном порядке
public class MergeSortedLists {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[][] lists = new int[n][];
        for (int i = 0; i < n; i++) {
            int len = scanner.nextInt();
            lists[i] = new int[len];
            for (int j = 0; j < len; j++) {
                lists[i][j] = scanner.nextInt();
            }
        }

        IntMinHeap heap = new IntMinHeap();
        int[] pos = new int[n]; // на каком элементе каждого списка сейчас стоим

        // в куче лежит текущий элемент каждого непустого списка и его номер
        for (int i = 0; i < n; i++) {
            if (lists[i].length > 0) {
                heap.add(lists[i][0], i);
            }
        }

        StringBuilder result = new StringBuilder();
        while (!heap.isEmpty()) {
            // минимум среди текущих элементов - следующий в ответе
            int value = heap.peek();
            int listIndex = heap.peekTag();
            heap.removeMin();

            if (result.length() > 0) {
                result.append(" ");
            }
            result.append(value);

            // докидываем в кучу следующий элемент из того же списка
            pos[listIndex]++;
            if (pos[listIndex] < lists[listIndex].length) {
                heap.add(lists[listIndex][pos[listIndex]], listIndex);
            }
        }

        System.out.println(result);
    }
}
