package for_txt_4;

enum Planet {
    EARTH(5.976e+24, 6.37814e6),
    MARS(6.421e+23, 3.3972e6);

    private final double mass;   // в килограммах
    private final double radius; // в метрах
    private static final double G = 6.67300E-11;

    // Конструктор в enum всегда private (пишется без модификатора)
    Planet(double mass, double radius) {
        this.mass = mass;
        this.radius = radius;
    }

    public double surfaceGravity() {
        return G * mass / (radius * radius);
    }
}


public class PlanetClass {
}
