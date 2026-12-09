package exercises;

// Класс для работы с ошибкой неверного типа данных введенного пользователем.
import java.util.InputMismatchException;

// Класс для работы с ошибкой не найденного файла.
import java.io.FileNotFoundException;

// Класс для создания читающей переменной
import java.util.Scanner;

// Главный класс, вызывает вспомогательные классы и методы.
public class Main {


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        // Оборачиваем логику кода в try{}catch{}, для обработки бросков-исключений(ошибок).
        try {

            // Основной массив
            double[] arr;

            // При запуске программы с аргументами используем вспомогательный модуль и операции ветвления.
            if (args.length >0){

                // Переменная n - будущая величина массива, принимает значение (величину) из введенного аргумента args.
                int n = argspars.pars(args);

                // Если вспомогательный модуль вернул -1.
                if (n == -1) {
                    return; // Выходим, если пользователь запросил справку
                }


                arr=new double[n];

                // Заполняем массив спомощью вспомогательного класса randfunc.
                randfunc.fillRandom(arr, 10.0, 25.0);
            } else {


                // Вслучае отсутсвия аргументов переходим к другой логике.
                System.out.println("Выберите действие: ");
                System.out.println("1) Создать новый массив ");
                System.out.println("2) Считать массив из файла ");


                // Величина строкового типа, содержить ответ пользователя.
                String answerMain = sc.next();


                if(answerMain.equals("1")){
                    System.out.println("Введите натуральное число n: ");
                    int n =sc.nextInt();
                    if (n<=0){
                        throw new IllegalArgumentException("Число n должно быть натуральным (больше 0).");
                    }
                    arr=new double [n];
                    randfunc.fillRandom(arr, 10.0, 25.0);


                } else if (answerMain.equals("2")){
                    System.out.println("Введите имя файла: ");

                    // Переменная строкового типа содержит имя файла, из которого будем считывать arr.
                    String fileName = sc.next();

                    // Заполняем arr на основании всопомгательного класса fileworker и модуля readarrFromFile
                    arr=fileworker.readarrFromFile(fileName);
                } else{
                    throw new IllegalArgumentException("Неверный выбор. Нужно ввести 1 или 2.");
                }
            }


            double[] ones = new double[arr.length];


            System.out.println("Массив A:");
            outwriting.arrayout(arr);


            System.out.println("\n");
            System.out.println("Массив B:");
            for (int i = 0; i < arr.length; i++) {
                ones[i] = -1;
            }
            outwriting.arrayout(ones);


            System.out.println("\n");

            // Вспомогательный класс перемножения массивов.
            arrMultip.multiparr(arr, ones);


            System.out.println("Решение задачи:");
            outwriting.arrayout(arr);

            // Логика сохранения файла за счет вспомогательного класса fileworker
            System.out.println("Сохранить ли результат в файл? (y/yes или n/no): ");
            String answerFile = sc.next();

            if (answerFile.equalsIgnoreCase("yes") || answerFile.equalsIgnoreCase("y")){
                System.out.println("Введите имя файла: ");
                String fileName= sc.next();
                fileworker.writearrToFile(fileName, arr);
                System.out.println("Массив сохранен в файл " + fileName);
            }
            /*
            Не требуется закрывать файл или очищать память, java работает с памятью автоматически.

            Во вспомогательный классах не требуется завершения работы сканера как cs.close().

            Почему? Потому что в классе Scanner реализован контрактный метод (implement) - связь между классом и интерфейсом.

            Контрактный метод связи между классом и интерфейсом, обеспечивает связь между Scanner и интерфейсом Closeable.

            Таким образом констркция try-with-resources автоматически закрывает сканер.
             */

            // Обработка ("поимка") исключений. Позволяет обработать ошибку выданную основным или вспомогательными классами/методами.
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: переданный аргумент должен быть целым числом.");
        } catch (InputMismatchException e) {
            System.err.println("Ошибка: некорректный формат данных (ожидалось число).");
        } catch (FileNotFoundException e) {
            System.err.println("Ошибка: файл не найден.");
        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }
}