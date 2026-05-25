package dk.alexandra.fresco.suite.spdz;

import dk.alexandra.fresco.framework.ProtocolCollection;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.builder.numeric.field.FieldElement;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.sce.evaluator.BatchEvaluationStrategy;
import dk.alexandra.fresco.framework.sce.evaluator.BatchedProtocolEvaluator;
import dk.alexandra.fresco.framework.sce.evaluator.BatchedStrategy;
import dk.alexandra.fresco.framework.util.OpenedValueStore;
import dk.alexandra.fresco.suite.ProtocolSuite.RoundSynchronization;
import dk.alexandra.fresco.suite.spdz.datatypes.SpdzSInt;
import dk.alexandra.fresco.suite.spdz.gates.SpdzMacCheckProtocol;
import dk.alexandra.fresco.suite.spdz.gates.SpdzOutputProtocol;
import java.security.SecureRandom;
import java.util.stream.StreamSupport;

/**
 * A default implementation of the round synchronization for spdz - mostly doing the MAC check if
 * needed.
 */
public class SpdzRoundSynchronization implements RoundSynchronization<SpdzResourcePool> {

    private static final int DEFAULT_VALUE_THRESHOLD = 1000000;

    private static final int DEFAULT_BATCH_SIZE = 128;

    private final int openValueThreshold;

    private final SpdzProtocolSuite spdzProtocolSuite;

    private final SecureRandom secRand;

    private boolean isCheckRequired = false;

    private final int batchSize;

    /**
     * Creates new {@link SpdzRoundSynchronization}.
     *
     * @param spdzProtocolSuite the spdz protocol suite which we will use for the mac-check
     * computation
     * @param openValueThreshold number of open values we accumulating before forcing mac-check (the
     * mac-check will always run if there are output gates but in order to reduce memory usage we will
     * run the mac-check even when there are no output gates yet but the threshold is exceeded)
     * @param batchSize batch size for mac-check protocol
     */
    public SpdzRoundSynchronization(SpdzProtocolSuite spdzProtocolSuite, int openValueThreshold, int batchSize) {
        this.spdzProtocolSuite = spdzProtocolSuite;
        this.secRand = new SecureRandom();
        this.openValueThreshold = openValueThreshold;
        this.batchSize = batchSize;
    }

    public SpdzRoundSynchronization(SpdzProtocolSuite spdzProtocolSuite) {
        this(spdzProtocolSuite, DEFAULT_VALUE_THRESHOLD, DEFAULT_BATCH_SIZE);
    }

    protected void doMacCheck(SpdzResourcePool resourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void finishedBatch(int gatesEvaluated, SpdzResourcePool resourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void finishedEval(SpdzResourcePool resourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeBatch(ProtocolCollection<SpdzResourcePool> protocols, SpdzResourcePool resourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getBatchSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
