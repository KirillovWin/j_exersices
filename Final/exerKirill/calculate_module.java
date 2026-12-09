package exerKirill;

public class calculate_module {
    public static final double G = 9.81;

    // Функция проверки ввода и значений
        public static void validateInputs(double height, double mass){

            assert height >= 0 : "Ошибка: значение высоты не может быть отрицательно";

            assert mass > 0 : "Ошибка: масса должна быть больше нуля";

            assert height <= 10000 : "Ошибка: высота не должна быть больше 10000 ";
        }

    public static void runTests() {
        double[] result = vaule_found(10.0, 2.0);

        assert Math.abs(result[0] - Math.sqrt((2 * 10.0) / 9.81)) < 1e-6 :
                "Ошибка расчета! Для h=10.0м ожидалось около " + Math.sqrt((2 * 10.0) / 9.81) + " сек, но метод вернул: " + result[0];
    }

    // Функция вычисления, внутри вызывает проверку значений
        public static double[] vaule_found (double h, double m) {

            validateInputs(h,m);

            double time = Math.sqrt(2 * h / G);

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
