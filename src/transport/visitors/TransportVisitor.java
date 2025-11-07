package transport.visitors;
import transport.transports.*;

public interface TransportVisitor {
    void visit(Car car);
    void visit(Bus bus);
    void visit(Bicycle bicycle);
    void visit(Train train);
}
