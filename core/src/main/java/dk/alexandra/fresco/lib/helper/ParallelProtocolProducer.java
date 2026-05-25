package dk.alexandra.fresco.lib.helper;

import dk.alexandra.fresco.framework.ProtocolCollection;
import dk.alexandra.fresco.framework.ProtocolProducer;
import dk.alexandra.fresco.framework.sce.resources.ResourcePool;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/**
 * A parallel producer contains a set of protocols producer that are asked to fill the collection
 * eagerly. Given some of the producers are lazy initialized this performs best - and hence does a
 * breadth first search for more protocols. THis skews the evalueration of the protocols in favor of
 * the first, but delivers the best performance in terms of memory.
 */
public class ParallelProtocolProducer implements ProtocolProducer {

    private final Deque<ProtocolProducer> subProducers;

    public ParallelProtocolProducer(List<ProtocolProducer> protocols) {
        subProducers = new ArrayDeque<>(protocols);
    }

    @Override
    public boolean hasNextProtocols() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ResourcePoolT extends ResourcePool> void getNextProtocols(ProtocolCollection<ResourcePoolT> protocolCollection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <ResourcePoolT extends ResourcePool> void iterate(Iterator<ProtocolProducer> iterator, ProtocolCollection<ResourcePoolT> protocolCollection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
