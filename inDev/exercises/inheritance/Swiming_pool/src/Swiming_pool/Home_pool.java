package Swiming_pool;

public class Home_pool extends Pool{
    private int length;
    private int width;
    private String typeFilter;

    public Home_pool(){
        super();
        length = 1;
        width = 1;
        typeFilter = "Песочный";
    }

    public Home_pool (int depth1, int temperature1, boolean isfilled1, int length1, int width1, String typeFilter1){
        super (depth1, temperature1, isfilled1);
        setLength(length1);
        setWidth(width1);
        setTypeFilter(typeFilter1);
    }

    public void setLength(int length1){

        if (length1 < 1){
            throw new IllegalArgumentException("Длина бассейна должна быть не менее 1м!");
        }
        length = length1;

    }

    public void setWidth(int width1){

        if (width1<1){
            throw new IllegalArgumentException("Ширина бассейна должна быть не менее 1м!");
        }
        width = width1;
    }

    public void setTypeFilter(String typeFilter1) {
        if (typeFilter1.equalsIgnoreCase("Песочный") || typeFilter1.equalsIgnoreCase("Картриджный") || typeFilter1.equalsIgnoreCase("Диатомовый")){
            typeFilter = typeFilter1;
        } else {throw new IllegalArgumentException("Необходимо написать один из трех типов филтрации (Песочный|Картриджный|Диатомовый)! ");}
    }

    public int getLength(){return length;}
    public int getWidth(){return width;}
    public String getTypeFilter(){return typeFilter;}

    @Override
    public double volumeFound() {return length*width*getDepth();}

    @Override
    public String toString(){
        return super.toString() + String.format("Длина: %d(м), Ширина: %d(м), Тип фильтрации: %s",length, width, typeFilter);
    }
}
