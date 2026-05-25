package dk.alexandra.fresco.framework.builder.numeric;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.BuildStep;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.value.SInt;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Default implementation which should only be used if for some reason preprocessing is not
 * possible.
 */
public class DefaultPreprocessedValues implements PreprocessedValues {

    private ProtocolBuilderNumeric builder;

    public DefaultPreprocessedValues(ProtocolBuilderNumeric builder) {
        this.builder = builder;
    }

    @Override
    public DRes<List<DRes<SInt>>> getExponentiationPipe(int pipeLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Inversion implements Computation<SInt, ProtocolBuilderNumeric> {

        private final DRes<SInt> value;

        public Inversion(DRes<SInt> value) {
            this.value = value;
        }

        @Override
        public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
