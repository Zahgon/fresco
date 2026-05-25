package dk.alexandra.fresco.logging;

import dk.alexandra.fresco.framework.ProtocolEvaluator;
import dk.alexandra.fresco.framework.ProtocolProducer;
import dk.alexandra.fresco.framework.builder.ProtocolBuilder;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.sce.resources.ResourcePool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EvaluatorLoggingDecorator<ResourcePoolT extends ResourcePool, Builder extends ProtocolBuilder> implements ProtocolEvaluator<ResourcePoolT>, PerformanceLogger {

    public static final String SCE_RUNNINGTIMES = "Evaluation time for evaluator ";

    private ProtocolEvaluator<ResourcePoolT> delegate;

    private List<Long> runtimeLogger;

    public EvaluatorLoggingDecorator(ProtocolEvaluator<ResourcePoolT> delegate) {
        this(delegate, new ArrayList<>());
    }

    EvaluatorLoggingDecorator(ProtocolEvaluator<ResourcePoolT> delegate, List<Long> runtimeLogger) {
        this.delegate = delegate;
        this.runtimeLogger = runtimeLogger;
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Long> getLoggedValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EvaluationStatistics eval(ProtocolProducer protocolProducer, ResourcePoolT resourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
