//название директории хранящей притложение
package  exerKirill;
//импорт из библеотеки инструментов класса сканер
import java.util.Scanner;

//основной блок кода содержащий процедуры/моудли
public class Main {

    static Scanner sc = new Scanner(System.in);
    static double height;
    static double [] total;
    static double mass;

    //главная состовляющая блока, основная логика кода, вызывает прописанные модули/процедуры

    public static void main(String[] args) {

        exerKirill.calculate_module.runTests();


        //операция ветвления - проверяет наличие аргументов в args
        if (args.length>0) {
            if (args[0].equals("--help") || args[0].equals("help")) {
                exerKirill.calculate_module.printHelp(); // TODO:сделай функцию для справки
                return;
            }
            if (args.length < 2) {
                System.out.println("Ошибка: Передано недостаточно аргументов.");
                System.out.println("Используйте: java --help или попробуйте ввести два аргумента c помощью Java [class_name] [height] [mass]");
                return;
            }
        }


            if (args.length==0){

                //вызов класса сканер, создание переменной sc
//присваевает функцию ввода через операнд system.in

                System.out.println(" ");
                System.out.println("Программа для рассчета времени падения предмета, конечной скорости и кинетической энергии");
                System.out.println("без начальной скорости, в идеальных условиях");
                System.out.println(" ");
                System.out.println("Введите h, m: ");

//блок переменных, где: h = действительное, высота.
//m масс предмета
//t массив хранящий общий return фунции


            try {

                //указываем, что надо считать дробное число
                height = sc.nextDouble();
                mass = sc.nextDouble();
                if (height == 10000){
                    System.out.println("Первый аргумент h должен быть меньше 10000");
                    return;
                }

                total = exerKirill.calculate_module.vaule_found(height, mass);
                System.out.printf("Предмет приземлится через %.2f сек., с конечной скооростью %.2f, кинетическая эергия равна = %.2f", total[0], total[1], total[2]);
                }
            catch (Exception e){

                System.out.println("Ошибка при вводе аргументов, используйте числа");
            }
            }

            // При правильном количестве аргументов считываем их с args
            if (args.length == 2) {
                try {

                    height = Double.parseDouble(args[0]);
                    mass = Double.parseDouble(args[1]);
                    if (height == 10000){

                        System.out.println("Первый аргумент h должен быть меньше 10000");
                        return;
                    }

                    total = exerKirill.calculate_module.vaule_found(height, mass);
                    System.out.printf("Предмет приземлится через %.2f сек., с конечной скооростью %.2f, кинетическая эергия равна = %.2f", total[0], total[1], total[2]);
                }

                catch (NumberFormatException e) {

                    System.out.println("Ошибка при вводе аргументов, используйте числа");
                }

            }



    }
}