package ecoTransport.transports;
import ecoTransport.visitors.TransportVisitor;

public class Bus implements Transport{
    private final String name;
    private final double distance;
    private final int passengers;

    public Bus(String name, double distance, int passengers) {
        this.name = name;
        this.distance = distance;
        this.passengers = passengers;
    }
    public double getDistance() {
        return distance;
    }
    public int getPassengers() {
        return passengers;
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
