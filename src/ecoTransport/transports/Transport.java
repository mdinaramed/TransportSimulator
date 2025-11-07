package ecoTransport.transports;
import ecoTransport.visitors.TransportVisitor;

public interface Transport {
    String getName();
    void accept(TransportVisitor visitor);
}
