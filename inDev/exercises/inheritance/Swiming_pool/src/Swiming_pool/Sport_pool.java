package Swiming_pool;


// extends позволяет наследовать поля другого (родительского) класса
public class Sport_pool extends Pool {

    // собственные поля: кол-во дорожек, и проходят ли соревнования? (event)
    private int swimLanes;
    private int length;
    private int width;
    private boolean event;

    public Sport_pool(){
        super();
        swimLanes = 2;
        length = 25;
        width= 6;
        event = true;
    }

    // конструктор, который использует ключевое слово super
    // Super - служит ссылкой на родительский класс
    public Sport_pool(int depth1, int temperature1, boolean isfilled1, int swimLanes1, int length1, int width1, boolean event1){
        super (depth1, temperature1, isfilled1);
        setLanes(swimLanes1);
        setLength(length1);
        setWidth(width1);
        setEvent(event1);

    }

    public void setLanes(int swimLanes1){
        if (swimLanes1 < 2) {
            throw new IllegalArgumentException("В спортивном бассейне должно быть более одной дорожки! ");
        } else {
            swimLanes = swimLanes1;
        }
    }

    public void setLength(int length1){

        if (length1 < 25){
            throw new IllegalArgumentException("Длина бассейна должна быть не менее 25м!");
        }
        length = length1;

    }

    public void setWidth(int width1){

        if (width1<6){
            throw new IllegalArgumentException("Ширина бассейна должна быть не менее 6м!");
        }
        width = width1;
    }

    public void setEvent(boolean event1){

        event = event1;

    }

    public int getSwimLanes(){return swimLanes;}
    public int getLength(){return length;}
    public int getWidth(){return width;}
    public  boolean getEvent(){return event;}



    @Override
    public double volumeFound() {
        return length*width*getDepth();
    }


    @Override
    public String toString(){
    return super.toString() + String.format("Дорожки: %d(шт), Длина: %d(м), Ширина: %d(м),  Соревнования: %s", swimLanes, length, width, event ? "да" : "нет");
    }

}
