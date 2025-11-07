package transport.transports;
import transport.visitors.TransportVisitor;

public interface Transport {
    String getName();
    void accept(TransportVisitor visitor);
}
