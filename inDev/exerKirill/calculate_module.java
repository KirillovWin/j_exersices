package exerKirill;

public class calculate_module {
    public static final double G = 9.81;



    /*
    функция void, не возвращает значений
    assert - инструмент проверки логических предположений
    В данном случае конечного результата функции вычислений с приблеженно истинным, на основании остатка (1e-6)
    */

    //TODO:1е-6 сделать ввиде константы 0.000001
    //Тест на бросок ошибки для ассертов

    public static void runTests_height() {

        final double o = 0.000001;
        double result10 = heigth_vaule(2008.0);
        assert Math.abs(result10 - 20.233096) < o :
                "Ошибка расчета! Для h=10.0м ожидалось около " + 1.427843 + " сек, но метод вернул: " + result10;

        double result18 = heigth_vaule(18.0);
        assert Math.abs(result18 - 1.915652) < o :
                "Ошибка расчета! Для h=18.0м ожидалось около " + 1.915652 + " сек, но метод вернул: " + result18;

        double result1 = heigth_vaule(1.0);
        assert Math.abs(result1 - 0.451523) < o :
                "Ошибка расчета! Для h=1.0м ожидалось около " + 0.451523 + " сек, но метод вернул: " + result1;
    }

    /*
    Бросок исключения throw - мехнанизм с помощью которого программа
    сигнализирует о возникновении ошибки или нестандартной ситуации во
    время выполненния кода.

    Вместо продолжения работы с девиантными данными, метод дает спец. объект-исключение
    <throw new Exception()> передавая управление вверх по цепочке вызовов,
    пока ошибка не получит обработку
     */
    //TODO:ЧТо бросакет что возвращает написать комментарий

    public static double heigth_vaule(double h){
        // операция ветвления для бросока исключения при высоте меньше 0
        if (h<0){
            // Создаем объукт-ошибку с текстовым сообщением и выбрасываем её, аварияна завершая работу "throw"
            throw new IllegalArgumentException("Значение высоты не может быть отрицательным");
        }

        double time = Math.sqrt(2 * h / G);
        return time;
    }

    // Функция вычисления, внутри вызывает проверку значений
        public static double[] vaule_found (double h, double m) {
            //вызов функции вычисления высоты
            double time = heigth_vaule(h);

            // операция ветвления для бросока исключения при массе меньше 0
            if (m < 0){
                throw new IllegalArgumentException("Значение массы не может быть отрицательным");
            }
            double velocity = G * time;

            double kenergy = (m * Math.pow(velocity, 2))/2;
            return new double[] {time, velocity, kenergy};

        }

        public static void printHelp(){
            System.out.println("==================================================");
            System.out.println("                СПРАВКА ИСПОЛЬЗОВАНИЯ             ");
            System.out.println("==================================================");
            System.out.println("Программа запущена с флагом помощи.");
            System.out.println();
            System.out.println("Использование:");
            System.out.println("  java Main [опции] [аргументы]");
            System.out.println("==================================================");
        };
}
