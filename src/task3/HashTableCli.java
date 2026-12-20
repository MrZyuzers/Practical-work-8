import java.util.Scanner;

// CLI для хеш-таблицы: читает q, затем q команд
public class HashTableCli {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringHashTable table = new StringHashTable();

        int q = scanner.nextInt();
        scanner.nextLine(); // доедаем строку с числом q

        for (int i = 0; i < q; i++) {
            if (!scanner.hasNextLine()) {
                break;
            }

            String line = scanner.nextLine().trim();
            String[] parts = line.split("\\s+");
            String command = parts[0].toUpperCase();

            // некорректная команда или нехватка аргументов - ERROR,
            // но процесс продолжает работу
            try {
                switch (command) {
                    case "PUT":
                        checkArgs(parts, 3);
                        table.put(parts[1], parts[2]);
                        System.out.println("OK");
                        break;
                    case "GET":
                        checkArgs(parts, 2);
                        String value = table.get(parts[1]);
                        System.out.println(value == null ? "NOT FOUND" : value);
                        break;
                    case "REMOVE":
                        checkArgs(parts, 2);
                        System.out.println(table.remove(parts[1]) ? "OK" : "NOT FOUND");
                        break;
                    case "HAS":
                        checkArgs(parts, 2);
                        System.out.println(table.containsKey(parts[1]) ? "YES" : "NO");
                        break;
                    case "SIZE":
                        checkArgs(parts, 1);
                        System.out.println(table.size());
                        break;
                    default:
                        System.out.println("ERROR");
                }
            } catch (RuntimeException e) {
                System.out.println("ERROR");
            }
        }
    }

    static void checkArgs(String[] parts, int expected) {
        if (parts.length != expected) {
            throw new IllegalArgumentException("неверное число аргументов");
        }
    }
}
