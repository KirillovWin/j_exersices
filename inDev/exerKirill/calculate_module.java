package exerKir;

public class calculate_module {
    public static final double G = 9.81;



    /*
    функция void, не возвращает значений
    assert - инструмент проверки логических предположений
    В данном случае конечного результата функции вычислений с приблеженно истинным, на основании остатка (1e-6)
    */

    public static void runTests_height() {

        double result10 = heigth_vaule(2008.0);
        assert Math.abs(result10 - 20.233096) < 1e-6 :
                "Ошибка расчета! Для h=10.0м ожидалось около " + 1.427843 + " сек, но метод вернул: " + result10;

        double result18 = heigth_vaule(18.0);
        assert Math.abs(result18 - 1.915652) < 1e-6 :
                "Ошибка расчета! Для h=18.0м ожидалось около " + 1.915652 + " сек, но метод вернул: " + result18;

        double result1 = heigth_vaule(1.0);
        assert Math.abs(result1 - 0.451523) < 1e-6 :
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

    public static double heigth_vaule(double h){

        if (h<0){
            throw new IllegalArgumentException("Значение высоты не может быть отрицательным");
        }


        double time = Math.sqrt(2 * h / G);
        return time;
    }

    // Функция вычисления, внутри вызывает проверку значений
        public static double[] vaule_found (double h, double m) {

            double time = heigth_vaule(h);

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
