package exercises;

public class arrMultip {
    public static void multiparr(double[] array, double[] mass) {
        for (int i=0; i<array.length; i++) {
            if (i % 2 ==0) {
                array[i] = array[i] * mass[i];
            }
        }
    }
}
