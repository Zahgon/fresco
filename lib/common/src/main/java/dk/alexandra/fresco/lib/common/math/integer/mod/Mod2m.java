package dk.alexandra.fresco.lib.common.math.integer.mod;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.compare.Comparison;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric.RandomAdditiveMask;
import java.math.BigInteger;
import java.util.List;

/**
 * Computes modular reduction of value mod 2^m.
 */
public class Mod2m implements Computation<SInt, ProtocolBuilderNumeric> {

    private final DRes<SInt> input;

    private final int m;

    private final int maxBitLength;

    private final int statisticalSecurityParameter;

    /**
     * Constructs new {@link Mod2m}.
     *
     * @param input                        value to reduce
     * @param m                            exponent (2^{m})
     * @param maxBitLength                 bitlength of the input
     * @param statisticalSecurityParameter Statistical security parameter
     */
    public Mod2m(DRes<SInt> input, int m, int maxBitLength, int statisticalSecurityParameter) {
        this.input = input;
        this.m = m;
        this.maxBitLength = maxBitLength;
        this.statisticalSecurityParameter = statisticalSecurityParameter;
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
