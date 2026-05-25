package dk.alexandra.fresco.lib.helper;

import dk.alexandra.fresco.framework.ProtocolCollection;
import dk.alexandra.fresco.framework.ProtocolProducer;
import dk.alexandra.fresco.framework.sce.resources.ResourcePool;
import java.util.function.Supplier;

/**
 * Creates a lazy protocol builder that wait until called upon before creating
 * it's own inner producer. It is decorating the original, inner producer by
 * guarding the creation based on the Supplier.
 */
public class LazyProtocolProducerDecorator implements ProtocolProducer {

    private ProtocolProducer innerProtocolProducer;

    private Supplier<ProtocolProducer> child;

    public LazyProtocolProducerDecorator(Supplier<ProtocolProducer> supplier) {
        this.child = supplier;
    }

    @Override
    public <ResourcePoolT extends ResourcePool> void getNextProtocols(ProtocolCollection<ResourcePoolT> protocolCollection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNextProtocols() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ProtocolProducer getInnerProtocolProducer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
