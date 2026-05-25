package dk.alexandra.fresco.lib.common.math.integer.division;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.compare.Comparison;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import dk.alexandra.fresco.lib.field.integer.BasicNumericContext;
import java.math.BigInteger;

/**
 * <p> This protocol implements integer division where both numerator and denominator are secret
 * shared. If the denominator is a known number {@link KnownDivisor} should be used instead. </p>
 *
 * <p> The protocol uses <a href= "https://en.wikipedia.org/wiki/Division_algorithm#Goldschmidt_division"
 * >Goldschmidt Division</a> (aka. the 'IBM Method'). </p>
 *
 * <p>Its results approximate regular integer division with n bits, where n is equal to {@link
 * BasicNumericContext#getMaxBitLength()} / 4. Just like
 * regular integer division, this division will always truncate the result instead of rounding.</p>
 */
public class SecretSharedDivisor implements Computation<SInt, ProtocolBuilderNumeric> {

    private final DRes<SInt> numerator;

    private final DRes<SInt> denominator;

    public SecretSharedDivisor(DRes<SInt> numerator, DRes<SInt> denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int log2(int number) {
        return (int) Math.ceil(Math.log(number) / Math.log(2));
    }

    private DRes<SInt> getBitLength(ProtocolBuilderNumeric builder, DRes<SInt> input, int maximumBitLength) {
        return AdvancedNumeric.using(builder).bitLength(input, maximumBitLength);
    }

    private DRes<SInt> exp2(ProtocolBuilderNumeric builder, DRes<SInt> exponent, int maxExponentLength) {
        return AdvancedNumeric.using(builder).exp(BigInteger.valueOf(2), exponent, maxExponentLength);
    }

    private DRes<SInt> shiftRight(ProtocolBuilderNumeric builder, DRes<SInt> input, int numberOfPositions) {
        return AdvancedNumeric.using(builder).rightShift(input, numberOfPositions);
    }
}
