package dk.alexandra.fresco.logging;

import dk.alexandra.fresco.framework.ProtocolCollection;
import dk.alexandra.fresco.framework.sce.evaluator.BatchEvaluationStrategy;
import dk.alexandra.fresco.framework.sce.evaluator.NetworkBatchDecorator;
import dk.alexandra.fresco.framework.sce.resources.ResourcePool;
import java.util.HashMap;
import java.util.Map;

public class BatchEvaluationLoggingDecorator<ResourcePoolT extends ResourcePool> implements BatchEvaluationStrategy<ResourcePoolT>, PerformanceLogger {

    public static final String BATCH_COUNTER = "AMOUNT_OF_BATCHES";

    public static final String BATCH_NATIVE_PROTOCOLS = "TOTAL_AMOUNT";

    public static final String BATCH_MIN_PROTOCOLS = "MIN_AMOUNT_PER_BATCH";

    public static final String BATCH_MAX_PROTOCOLS = "MAX_AMOUNT_PER_BATCH";

    private BatchEvaluationStrategy<ResourcePoolT> delegate;

    private long counter = 0;

    private long noNativeProtocols = 0;

    private long minNoNativeProtocolsPerBatch = Integer.MAX_VALUE;

    private long maxNoNativeProtocolsPerBatch = 0;

    public BatchEvaluationLoggingDecorator(BatchEvaluationStrategy<ResourcePoolT> batchEvaluation) {
        this.delegate = batchEvaluation;
    }

    @Override
    public void processBatch(ProtocolCollection<ResourcePoolT> protocols, ResourcePoolT resourcePool, NetworkBatchDecorator network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Long> getLoggedValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
