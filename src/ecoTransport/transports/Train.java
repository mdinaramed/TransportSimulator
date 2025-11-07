package ecoTransport.transports;
import ecoTransport.visitors.TransportVisitor;

public class Train implements Transport{
    private final String name;
    private final double distance;
    private final int wagons;

    public Train(String name, double distance, int wagons) {
        this.name = name;
        this.distance = distance;
        this.wagons = wagons;
    }
    public double getDistance() {
        return distance;
    }
    public int getWagons() {
        return wagons;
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
