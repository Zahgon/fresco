package dk.alexandra.fresco.framework.builder;

import dk.alexandra.fresco.framework.BuilderFactory;
import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.ProtocolProducer;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.lib.helper.LazyProtocolProducerDecorator;
import dk.alexandra.fresco.lib.helper.SequentialProtocolProducer;
import java.util.Arrays;
import java.util.List;

class BuildStepSingle<BuilderT extends ProtocolBuilderImpl<BuilderT>, OutputT, InputT> implements BuildStep.NextStepBuilder<BuilderT, OutputT, InputT> {

    private boolean parallel;

    private FrescoLambda<InputT, BuilderT, OutputT> function;

    BuildStepSingle(FrescoLambda<InputT, BuilderT, OutputT> function, boolean parallel) {
        super();
        this.function = function;
        this.parallel = parallel;
    }

    public Pair<ProtocolProducer, DRes<OutputT>> createNextStep(InputT input, BuilderFactory<BuilderT> factory, BuildStep<OutputT, BuilderT, ?> next) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private BuilderT createBuilder(BuilderFactory<BuilderT> factory) {
        if (parallel) {
            return factory.createParallel();
        } else {
            return factory.createSequential();
        }
    }
}
