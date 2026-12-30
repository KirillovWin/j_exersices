package Swiming_pool;



// класс бассейн
 public abstract class Pool {
    // общие поля: Глубина, Объем, Температура, Полный
    private int depth;
    private int temperature;
    private boolean isfilled;

    // конструктор с параметрами
    public Pool(int depth1, int temperature1, boolean isfilled1){
        setDepth(depth1);
        setTemperature(temperature1);
        setIsfilled(isfilled1);
    }

    // конструктор без параметров
    public Pool(){
        depth = 1;
        temperature = 0;
        isfilled = false;
    }

    public abstract double volumeFound();

    // сет глубины
    public void setDepth(int depth1) {
        if (depth1 <= 0){
            throw new IllegalArgumentException("Глубина должна быть больше нуля! ");
        }
        depth = depth1;
    }

    public void setTemperature(int temperature1){
        temperature = temperature1;
    }

    public  void setIsfilled(boolean isfilled1){
        isfilled = isfilled1;
    }

    public int getDepth() {return depth;}
    public int getTemperature() {return  temperature;}
    public boolean getIsfilled() {return isfilled;}

    @Override
    public String toString(){
        String info = String.format("Объем: %.2f(куб/м), Глубина: %d(м), Температура: %d(°C), Заполнен: %s ",volumeFound(), depth, temperature, isfilled ? "да" : "нет");
        return info;
    }
}
