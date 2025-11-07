package ecoTransport.visitors;
import java.util.ArrayList;
import java.util.List;
import ecoTransport.transports.*;

public class ReportVisitor implements TransportVisitor {
    private final List<String> reportLines = new ArrayList<>();

    @Override
    public void visit(Car car) {
        reportLines.add("Car: " + car.getName() + " -> distance " + car.getDistance() + " km");
    }

    @Override
    public void visit(Bus bus) {
        reportLines.add("Bus: " + bus.getName() + " -> " + bus.getPassengers() + " passengers");
    }

    @Override
    public void visit(Bicycle bicycle) {
        reportLines.add("Bicycle: " + bicycle.getName() + " -> clean energy");
    }

    @Override
    public void visit(Train train) {
        reportLines.add("Train: " + train.getName() + " -> wagons: " + train.getWagons());
    }

    public void printReport() {
        System.out.println("\nEcoTransport Summary Report");
        reportLines.forEach(System.out::println);
    }
}
