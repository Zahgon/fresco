package dk.alexandra.fresco.framework.sce.evaluator;

import dk.alexandra.fresco.framework.NativeProtocol;
import dk.alexandra.fresco.framework.NativeProtocol.EvaluationStatus;
import dk.alexandra.fresco.framework.ProtocolCollection;
import dk.alexandra.fresco.framework.sce.resources.ResourcePool;

public class SequentialStrategy<ResourcePoolT extends ResourcePool> implements BatchEvaluationStrategy<ResourcePoolT> {

    @Override
    public void processBatch(ProtocolCollection<ResourcePoolT> protocols, ResourcePoolT resourcePool, NetworkBatchDecorator networkBatchDecorator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
