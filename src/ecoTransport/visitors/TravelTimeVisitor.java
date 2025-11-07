package ecoTransport.visitors;
import ecoTransport.transports.*;

public class TravelTimeVisitor implements TransportVisitor {

    @Override
    public void visit(Car car) {
        double hours = car.getDistance() / 80;
        System.out.printf("%s travel time: %.2f hours%n",car.getName(),hours);
    }

    @Override
    public void visit(Bus bus) {
        double hours = bus.getDistance() / 60;
        System.out.printf("%s travel time: %.2f hours%n",bus.getName(),hours);
    }

    @Override
    public void visit(Bicycle bicycle) {
        double hours = bicycle.getDistance() / 15;
        System.out.printf("%s travel time: %.2f hours%n",bicycle.getName(),hours);
    }

    @Override
    public void visit(Train train) {
        double hours = train.getDistance() / 120;
        System.out.printf("%s travel time: %.2f hours%n",train.getName(),hours);
    }
}