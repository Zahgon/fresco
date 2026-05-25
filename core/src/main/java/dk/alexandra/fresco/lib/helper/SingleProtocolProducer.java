package dk.alexandra.fresco.lib.helper;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.NativeProtocol;
import dk.alexandra.fresco.framework.ProtocolCollection;
import dk.alexandra.fresco.framework.ProtocolProducer;
import dk.alexandra.fresco.framework.sce.resources.ResourcePool;

/**
 * A protocol producer that only produces a single protocol.
 */
public class SingleProtocolProducer<T> implements ProtocolProducer, DRes<T> {

    private NativeProtocol<T, ?> protocol;

    private boolean evaluated = false;

    private T result;

    public SingleProtocolProducer(NativeProtocol<T, ?> protocol) {
        this.protocol = protocol;
    }

    @SuppressWarnings({ "unchecked" })
    @Override
    public <ResourcePoolT extends ResourcePool> void getNextProtocols(ProtocolCollection<ResourcePoolT> protocolCollection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNextProtocols() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T out() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
