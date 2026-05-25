package dk.alexandra.fresco.lib.common.math.integer.division;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.builder.numeric.field.FieldDefinition;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.compare.Comparison;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import dk.alexandra.fresco.lib.field.integer.BasicNumericContext;
import java.math.BigInteger;

/**
 * This protocol is an implementation of Euclidean division on integers with a secret shared
 * dividend and a known divisor. The dividend must have bit length smaller than half the
 * maxBitLength (available via {@link ProtocolBuilderNumeric#getBasicNumericContext})
 * in order for the division protocol to produce a precise result.
 */
public class KnownDivisor implements Computation<SInt, ProtocolBuilderNumeric> {

    private final DRes<SInt> dividend;

    private final BigInteger divisor;

    /**
     * Constructs a division computation where the divisor is publicly known.
     *
     * @param dividend the dividend
     * @param divisor  the publicly known divisor
     */
    public KnownDivisor(DRes<SInt> dividend, BigInteger divisor) {
        this.dividend = dividend;
        this.divisor = divisor;
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
