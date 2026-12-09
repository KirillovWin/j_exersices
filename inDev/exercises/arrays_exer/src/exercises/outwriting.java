package exercises;


// module outwriting - осуществляет вывод массива в 10 элементов на строку

public class outwriting {

    public static void arrayout(double[] mass){

        for (int i = 0; i< mass.length; i++){

            // [%2d] - где 2, это место под номер ячейки массива.
            System.out.printf("[%2d] = %.2f ", i, mass[i]);

            // При каждом 10 элементе (i+1 делится(%) на 10 без остатка)
            // делаем перенос строки (println())
            if ((i+1)%10==0){
                System.out.println();
            }
        }

        // Если длинна массива (length) не делится нацело
        // В конце все равно делаем отступ в одну строку (println())
        if (mass.length % 10 != 0) {
            System.out.println();
        }
    }
}
