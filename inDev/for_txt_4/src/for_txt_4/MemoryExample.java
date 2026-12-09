package for_txt_4;

public class MemoryExample {
    // 1. Статическая переменная: имя и ссылка лежат в Metaspace.
    // Сам объект строки "OOP_Course" лежит в Куче (String Pool).
    static String courseName = "OOP_Course";

    public static void main(String[] args) { // Создается фрейм метода main() в Стеке
        int a = 10;                          // Примитив 'a' со значением 10 лежит прямо в Стеке
        int[] arr = new int[3];              // Ссылка 'arr' — в Стеке; сам массив [0, 0, 0] — в Куче
        Student st = new Student("Иван");    // Ссылка 'st' — в Стеке; объект Student — в Куче
    } // Фрейм main() уничтожается. Ссылки 'arr' и 'st' исчезают. Объекты в Куче готовы к удалению GC.
}
