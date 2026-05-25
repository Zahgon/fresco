package dk.alexandra.fresco.framework.sce.evaluator;

import dk.alexandra.fresco.framework.ProtocolEvaluator;
import dk.alexandra.fresco.framework.ProtocolProducer;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.sce.resources.ResourcePool;
import dk.alexandra.fresco.suite.ProtocolSuite;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Protocol evaluator implementation which works by evaluating native protocols in batches of a
 * certain batch size. How each batch is evaluated is up to the given batch evaluation strategy.
 * Each batch is required to contain only functionally independent native protocols.
 *
 * @param <ResourcePoolT> The resource pool type to use
 */
public class BatchedProtocolEvaluator<ResourcePoolT extends ResourcePool> implements ProtocolEvaluator<ResourcePoolT> {

    private Logger logger = LoggerFactory.getLogger(BatchedProtocolEvaluator.class);

    private static final int MAX_EMPTY_BATCHES_IN_A_ROW = 10;

    private final BatchEvaluationStrategy<ResourcePoolT> batchEvaluator;

    private final ProtocolSuite<ResourcePoolT, ?> protocolSuite;

    private final int maxBatchSize;

    public BatchedProtocolEvaluator(BatchEvaluationStrategy<ResourcePoolT> batchEvaluator, ProtocolSuite<ResourcePoolT, ?> protocolSuite) {
        this(batchEvaluator, protocolSuite, 4096);
    }

    public BatchedProtocolEvaluator(BatchEvaluationStrategy<ResourcePoolT> batchEvaluator, ProtocolSuite<ResourcePoolT, ?> protocolSuite, int maxBatchSize) {
        this.batchEvaluator = Objects.requireNonNull(batchEvaluator);
        this.maxBatchSize = maxBatchSize;
        this.protocolSuite = Objects.requireNonNull(protocolSuite);
    }

    @Override
    public EvaluationStatistics eval(ProtocolProducer protocolProducer, ResourcePoolT resourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private NetworkBatchDecorator createSceNetwork(ResourcePool resourcePool, Network network) {
        return new NetworkBatchDecorator(resourcePool.getNoOfParties(), network);
    }
}
