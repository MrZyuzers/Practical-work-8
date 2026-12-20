import java.util.Scanner;

// поиск подстроки алгоритмом Рабина-Карпа
// ввод: text и pattern отдельными строками, вывод: YES или NO
public class RabinKarp {
    static final int BASE = 31;
    static final long MOD = 1000000007L;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.hasNextLine() ? scanner.nextLine().trim() : "";
        String pattern = scanner.hasNextLine() ? scanner.nextLine().trim() : "";

        System.out.println(contains(text, pattern) ? "YES" : "NO");
    }

    static boolean contains(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();

        if (m > n) {
            return false; // образец длиннее текста - совпадений нет
        }

        // старшая степень основания, нужна для удаления левого символа окна
        long highPower = 1;
        for (int i = 0; i < m - 1; i++) {
            highPower = (highPower * BASE) % MOD;
        }

        // хеши образца и первого окна
        long patternHash = 0;
        long windowHash = 0;
        for (int i = 0; i < m; i++) {
            patternHash = (patternHash * BASE + code(pattern.charAt(i))) % MOD;
            windowHash = (windowHash * BASE + code(text.charAt(i))) % MOD;
        }

        // двигаем окно по тексту
        for (int i = 0; i + m <= n; i++) {
            if (windowHash == patternHash) {
                // хеши совпали - обязательно сравниваем символы
                if (equalsAt(text, pattern, i)) {
                    return true;
                }
            }

            // переход к следующему окну за O(1):
            // убираем левый символ, сдвигаем разряды, добавляем правый
            if (i + m < n) {
                windowHash = (windowHash - code(text.charAt(i)) * highPower % MOD + MOD) % MOD;
                windowHash = (windowHash * BASE + code(text.charAt(i + m))) % MOD;
            }
        }
        return false;
    }

    // посимвольное сравнение окна с образцом
    static boolean equalsAt(String text, String pattern, int start) {
        for (int j = 0; j < pattern.length(); j++) {
            if (text.charAt(start + j) != pattern.charAt(j)) {
                return false;
            }
        }
        return true;
    }

    static int code(char c) {
        return c - 'a' + 1; // a=1, ..., z=26
    }
}
