package exercises;

//Подключение вспомогательного класса Random
import java.util.Random;

// Класс randfunc - помогает заполнить массив случайными числами
// исходя из входных значений (Величина значений, минимум, максимум из которых выбирать число)
public class randfunc {

    public static void fillRandom(double[] array, double min, double max) {

        // Класс Random создает новую переменную ссылочного типа random.
        // Переменная отсылает на созданный объект new Random => генератор случайных чисел.
        Random random = new Random();

        // Перебираем массив и заполняем случайными числами через random.nextDouble(диапазон)
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextDouble(min, max);
        }
    }
}