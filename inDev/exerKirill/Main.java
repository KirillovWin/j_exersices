

/*
Программа №1

Подготовил студент ИВТ-25 Кириллов К.О.


Программа предназначена для нахождения времени падения  объекта с высаты, заданной пользователем.
При вычислениях учитываются: ускорение свободного падения (const g).
Не учитываются: сопротивление воздуха, вес, форма.
 */



//название директории хранящей основной класс
package exerKir;
import java.util.InputMismatchException;
import java.util.Scanner;




/*

При создании объектов: функции, ссылочные типы, простые типы, должны принадлежать классу.
Они могут быть либо закртыми от внешних модулей - private -;
Либо быть общедоступными для облегчения поиска программой и сокращения вычислений - public +;
Так же имеют место быть скрытые объекты, видны только в своем классе и классах наследниках - protected #;
Объекты видимые в пределах текущего пакета - default;

 */

//основной блок (класс) кода содержащий функции/модули
public class Main {

    /*
    static Scanner sc = new Scanner(System.in) - переменная sc класса Scanner из библиотеки java.util.Scanner;
    Нужна для считывания данных с клавиатуры;
     */
    static Scanner sc = new Scanner(System.in);
    static double height;
    static double [] total;
    static double mass;
    static  double fall_time;

    //главная состовляющая блока, основная логика кода, вызывает прописанные модули/процедуры,
    // как главная функция, ничего не возвращает в конце поэтому void

    public static void main(String[] args) {

        exerKirill.calculate_module.runTests_height();


        //операции ветвления - проверяют наличие аргументов в args
        if (args.length>0) {
            if (args[0].equals("--help") || args[0].equals("help")) {
                exerKirill.calculate_module.printHelp(); // TODO:сделай функцию для справки
                return;
            }
            if (args.length < 2) {
                throw new IllegalArgumentException("значение высоты не может быть отрицательно");
            }
        }

        if (args.length==0){

            //вызов класса сканер, создание переменной sc
            //присваевает функцию ввода через операнд system.in

            System.out.println(" ");
            System.out.println("Программа для рассчета времени падения предмета, конечной скорости и кинетической энергии");
            System.out.println("без начальной скорости, в идеальных условиях");
            System.out.println(" ");
            System.out.println("Введите h(высота в метрах), m(масса в кг.): ");

            //блок переменных, где: h = действительное, высота.
            //m масс предмета
            //t массив хранящий общий return фунции
            // используем try catch, для ввода переменных с поверхностной проеркой на ввод

            try {
                //указываем, что надо считать дробное число
                height = sc.nextDouble();

                mass = sc.nextDouble();

                fall_time = exerKirill.calculate_module.heigth_vaule(height);

                total = exerKirill.calculate_module.vaule_found(height, mass);
                // Цикл по метрам (от 0 до полной высоты)
                for (int i = 0; i <= height; i++) {
                    double[] count = exerKirill.calculate_module.vaule_found((double) i, mass);

                    System.out.printf("Предмет пролетел %2.2f м | Прошло времени: %.2f сек | Набранная скорость предмета %.2f м/сек. | Кинетическая энергия %.2f Дж.\n",
                            (double) i, count[0], count[1], count [2]);
                    }
                    System.out.println("\n");
                    System.out.printf("Первичные данные: Время, через которое упадет предмет = %.2f сек.\n", fall_time);
                    System.out.printf("Вторичные данные: Конечная скорость %.2f м/с, кинетическая эергия равна = %.2f Дж \n", total[1], total[2]);
                    System.out.println("\n");
            }
            catch (IllegalArgumentException e){

                System.out.println("Ошибка при вводе аргументов: " + e.getMessage());
            } catch (InputMismatchException e){
                System.out.println("Ошибка: Введено не число!");

                //Необходимое считывание ошибочных объектов, чтобы в случае повторного выпонления комманды
                // sc.nextDouble не пытался считать предыдущие не верные данные, т.к. они остаются в буфере.
                sc.nextLine();

            }
        }

        // При правильном количестве аргументов считываем их с args
        if (args.length == 2) {
            try {

                height = Double.parseDouble(args[0]);
                mass = Double.parseDouble(args[1]);

                fall_time = exerKirill.calculate_module.heigth_vaule(height);
                total = exerKirill.calculate_module.vaule_found(height, mass);
                for (int i = 0; i <= height; i++) {
                    double[] count = exerKirill.calculate_module.vaule_found((double) i, mass);

                    System.out.printf("Предмет пролетел %2.2f м | Прошло времени: %.2f сек | Набранная скорость предмета %.2f м/сек. | Кинетическая энергия %.2f Дж.\n",
                            (double) i, count[0], count[1], count [2]);
                }
                System.out.println("\n");
                System.out.printf("Первичные данные: Время, через которое упадет предмет = %.2f сек.\n", fall_time);
                System.out.printf("Вторичные данные: Конечная скорость %.2f м/с, кинетическая эергия равна = %.2f Дж \n", total[1], total[2]);
                System.out.println("\n");
            }

            catch (IllegalArgumentException e){

                System.out.println("Ошибка при вводе аргументов: " + e.getMessage());
            }

        }



    }
}