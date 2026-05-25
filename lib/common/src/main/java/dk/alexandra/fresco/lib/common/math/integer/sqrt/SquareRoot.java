package dk.alexandra.fresco.lib.common.math.integer.sqrt;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import java.math.BigInteger;

/**
 * This class implements a protocol for approximating the square root of a secret shared integer
 * using the
 * <a href= "https://en.wikipedia.org/wiki/Methods_of_computing_square_roots#Babylonian_method"
 * >Babylonian Method</a>.
 */
public class SquareRoot implements Computation<SInt, ProtocolBuilderNumeric> {

    // Input
    private final DRes<SInt> input;

    private final int maxInputLength;

    public SquareRoot(DRes<SInt> input, int maxInputLength) {
        this.input = input;
        this.maxInputLength = maxInputLength;
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Calculate the base-2 logarithm of <i>x</i>, <i>log<sub>2</sub>(x)</i>.
     */
    private static int log2(int x) {
        return (int) (Math.log(x) / Math.log(2));
    }

    private static final class IterationState implements DRes<IterationState> {

        private final int iteration;

        private final DRes<SInt> value;

        private IterationState(int iteration, DRes<SInt> value) {
            this.iteration = iteration;
            this.value = value;
        }

        @Override
        public IterationState out() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
