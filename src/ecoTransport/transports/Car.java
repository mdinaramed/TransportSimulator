package ecoTransport.transports;
import ecoTransport.visitors.TransportVisitor;

public class Car implements Transport{
    private final String name;
    private final double distance;
    public Car(String name, double distance) {
        this.name = name;
        this.distance = distance;
    }
    public double getDistance() {
        return distance;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void accept(TransportVisitor visitor) {
        visitor.visit(this);
    }
}
