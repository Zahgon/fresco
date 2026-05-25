package dk.alexandra.fresco.lib.common.math.integer.exp;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import java.math.BigInteger;

/**
 * Computes the exponentiation when only the exponent is secret. We require the knowledge of the
 * maximum bit size of the exponent.
 */
public class ExponentiationOpenBase implements Computation<SInt, ProtocolBuilderNumeric> {

    private final BigInteger base;

    private final DRes<SInt> exponent;

    private final int maxExponentBitLength;

    public ExponentiationOpenBase(BigInteger base, DRes<SInt> exponent, int maxExponentBitLength) {
        this.base = base;
        this.exponent = exponent;
        this.maxExponentBitLength = maxExponentBitLength;
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
