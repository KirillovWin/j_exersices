package for_txt_4;

public class FormatDemo {
    public static void main(String[] args) {
        String product = "Ноутбук";
        int quantity = 3;
        double price = 74990.5678;

        // 1. Вывод напрямую в консоль через printf
        // %-10s — строка шириной 10 символов с выравниванием по левому краю
        // %03d  — целое число шириной 3 символа с ведущими нулями
        // %.2f  — дробное число с округлением до 2 знаков (копеек)
        System.out.printf("Товар: %-10s | Кол-во: %03d шт. | Цена: %.2f руб.%n",
                product, quantity, price);

        // 2. Формирование строки в переменную через String.format
        String receiptLine = String.format("Итого к оплате: %.2f руб.", price * quantity);
        System.out.println(receiptLine);
    }
}
