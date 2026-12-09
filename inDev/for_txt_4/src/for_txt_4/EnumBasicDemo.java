package for_txt_4;

enum OrderStatus {
    NEW,        // Новый
    PROCESSING, // В обработке
    SHIPPED,    // Отправлен
    DELIVERED   // Доставлен
}

public class EnumBasicDemo {
    public static void main(String[] args) {
        OrderStatus currentStatus = OrderStatus.PROCESSING;

        // Сравнение enum безопасно делать через == (так как каждый элемент существует в 1 экземпляре)
        if (currentStatus == OrderStatus.PROCESSING) {
            System.out.println("Заказ собирается на складе.");
        }

        // Полезные встроенные методы любого enum:
        System.out.println("Имя константы: " + currentStatus.name());       // "PROCESSING"
        System.out.println("Порядковый номер (с 0): " + currentStatus.ordinal()); // 1

        // Преобразование из строки (например, пришло от пользователя)
        OrderStatus parsed = OrderStatus.valueOf("SHIPPED");
        System.out.println("Распознанный статус: " + parsed);
        // Перебор всех возможных значений через values()
        System.out.print("Все статусы: ");
        for (OrderStatus status : OrderStatus.values()) {
            System.out.print(status + " ");
        }
    }
}

