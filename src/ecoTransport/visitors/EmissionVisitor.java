package ecoTransport.visitors;
import ecoTransport.transports.*;

public class EmissionVisitor implements TransportVisitor {

    @Override
    public void visit(Car car) {
        double emission = car.getDistance() * 0.12;
        System.out.printf("%s emitted %.2f kg of CO2%n",car.getName(),emission);
    }

    @Override
    public void visit(Bus bus) {
        double emission = (bus.getDistance() * 0.8) / bus.getPassengers();
        System.out.printf("%s emitted %.2f kg of CO2 per passenger%n",bus.getName(),emission);
    }

    @Override
    public void visit(Bicycle bicycle) {
        System.out.printf("%s emitted 0.00 kg of CO2%n",bicycle.getName());
    }

    @Override
    public void visit(Train train) {
        double emission = train.getDistance() * 0.05;
        System.out.printf("%s emitted %.2f kg of CO2%n",train.getName(),emission);
    }
}
