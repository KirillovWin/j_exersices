package Swiming_pool;

public class Frame_pool extends Pool{

    private int radius;
    private String material;

    public Frame_pool(){
        super();
        radius = 1;
        material = "пластиковый";
    }
    public Frame_pool(int depth1, int temperature1, boolean isfilled1, int radius1, String material1){
        super (depth1, temperature1, isfilled1);
        setRadius(radius1);
        setMaterial(material1);
    }

    public void setRadius(int radius1){
        if (radius1<1){
            throw new IllegalArgumentException("Радиус не может быть меньше единицы! ");
        }
        radius = radius1;
    }

    public void setMaterial(String material1){
        if (material1.equalsIgnoreCase("металлический") || material1.equalsIgnoreCase("пластиковый")){
            material = material1;
        } else{ throw new IllegalArgumentException("Каркас бассейна должен быть либо металлический либо пластиковый! ");
        }
    }

    public int getRadius() {return radius;}
    public String getMaterial() {return material;}

    @Override
    public double volumeFound() {
        return Math.PI*radius*radius*getDepth();
    }

    @Override
    public String toString(){
        return super.toString() + String.format("Радиус: %d(м), Материал: %s", radius, material);
    }
}
