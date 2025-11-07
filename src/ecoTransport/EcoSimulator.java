package ecoTransport;
import java.util.*;
import ecoTransport.transports.*;
import ecoTransport.visitors.*;

public class EcoSimulator {
    public static void main(String[] args) {
        List<Transport> transports = new ArrayList<>();
        transports.add(new Car("Toyota Camry", 120));
        transports.add(new Bus("City Bus", 80, 40));
        transports.add(new Bicycle("Mountain Bike", 15));
        transports.add(new Train("Express Train", 500, 10));

        EmissionVisitor emission = new EmissionVisitor();
        CostVisitor cost = new CostVisitor(530);
        TravelTimeVisitor time = new TravelTimeVisitor();
        ReportVisitor report = new ReportVisitor();

        System.out.println("\nEmission Report");
        transports.forEach(t -> t.accept(emission));

        System.out.println("\nCost Report");
        transports.forEach(t -> t.accept(cost));

        System.out.println("\nTravel Time Report");
        transports.forEach(t -> t.accept(time));

        transports.forEach(t -> t.accept(report));
        report.printReport();
    }
}