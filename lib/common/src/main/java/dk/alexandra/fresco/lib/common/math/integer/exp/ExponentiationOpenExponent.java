package dk.alexandra.fresco.lib.common.math.integer.exp;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import java.math.BigInteger;

/**
 * Computes the exponentiation when the exponent is public.
 */
public class ExponentiationOpenExponent implements Computation<SInt, ProtocolBuilderNumeric> {

    private final DRes<SInt> base;

    private final BigInteger exponent;

    /**
     * A new exponentiation computation with secret base and open exponent.
     *
     * @param x the base as a deferred result
     * @param e the exponent, must be strictly larger than 0.
     * @throws IllegalArgumentException if handed an exponent that is less than or equal 0
     */
    public ExponentiationOpenExponent(DRes<SInt> x, BigInteger e) {
        this.base = x;
        this.exponent = e;
        if (exponent.compareTo(BigInteger.ZERO) <= 0) {
            throw new IllegalArgumentException("This computation does not support exponent being equal to or less than 0");
        }
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class IterationState implements DRes<IterationState> {

        final BigInteger exponent;

        final DRes<SInt> accEven;

        final DRes<SInt> accOdd;

        private IterationState(BigInteger exponent, DRes<SInt> accEven, DRes<SInt> accOdd) {
            this.exponent = exponent;
            this.accEven = accEven;
            this.accOdd = accOdd;
        }

        @Override
        public IterationState out() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
