package ecoTransport.visitors;
import ecoTransport.transports.*;

public class CostVisitor implements TransportVisitor {
    private final double Kzt;

    public CostVisitor(double Kzt) {
        if (Kzt <= 0) throw new IllegalArgumentException("Kzt must be > 0");
        this.Kzt = Kzt;
    }

    @Override
    public void visit(Car car) {
        double costUsd = car.getDistance() * 0.09;
        double costKzt = costUsd * Kzt;
        System.out.printf("%s trip cost: %.2f KZT%n",car.getName(),costKzt);
    }

    @Override
    public void visit(Bus bus) {
        double costUsd = bus.getDistance() * 0.05;
        double costKzt = costUsd * Kzt;
        System.out.printf("%s total trip cost: %.2f KZT%n",bus.getName(),costKzt);
    }

    @Override
    public void visit(Bicycle bicycle) {
        System.out.printf("%s trip cost: 0 KZT (eco-friendly)%n",bicycle.getName());
    }

    @Override
    public void visit(Train train) {
        double costUsd = train.getDistance() * 0.07;
        double costKzt = costUsd * Kzt;
        System.out.printf("%s trip cost: %.2f KZT%n",train.getName(),costKzt);
    }
}