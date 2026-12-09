package exercises;


// Класс обработки аргументов
public class argspars {

    // Метод возвращает готовое число n или -1, если программа должна завершиться после --help.
    /*
    Однако мы не будем прописывать throw NumberFormatException, в объявлении метода, так как ошибка хоть и может

    быть брошена преобразователем Integer.parseInt(args[0]), но ошибка относится к классу непроверяемых ошибок

    и отправляется к вызвавшему методу сама.
     */


    public static int pars(String[] args) {

        // Если передали хотябы один аргумент
        if (args.length > 0) {

            // Если первый аргумент эквивалентен сигналу о помощи
            if (args[0].equalsIgnoreCase("--help") || args[0].equalsIgnoreCase("help")) {
                printHelp();
                return -1;
            }

            // Если аргумент не сигнал помощи, тогда скорее всего это число.
            //  Integer.parseInt() - попытка преобразовать string аргумент в integer
            if (args.length == 1 || args.length == 2) {
                int n = Integer.parseInt(args[0]); // Может выбросить NumberFormatException
                if (n <= 0) {
                    throw new IllegalArgumentException("Число n должно быть натуральным (больше 0).");
                }
                return n;
            }
            if (args.length > 2) {
                throw new IllegalArgumentException("Слишком много аргументов. Используйте --help для справки.");
            }
        }
        return -1;

    }

    // void метод вывода справки
    public static void printHelp() {
        System.out.println("Справка по использованию программы:");
        System.out.println("  java exercises.Main <n>   - запуск с указанием размера массива (n > 0)");
        System.out.println("  java exercises.Main <n> <name.txt>   - запуск с указанием размера массива и именем файла (формат .txt)");
        System.out.println("  java exercises.Main help  - вывод этой справки");
    }
}