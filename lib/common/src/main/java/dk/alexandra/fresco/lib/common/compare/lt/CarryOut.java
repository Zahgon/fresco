package dk.alexandra.fresco.lib.common.compare.lt;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.logical.Logical;
import dk.alexandra.fresco.lib.common.util.SIntPair;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Given values a and b represented as bits, computes if a + b overflows, i.e., if the addition
 * results in a carry.
 */
public class CarryOut implements Computation<SInt, ProtocolBuilderNumeric> {

    private final List<BigInteger> openBits;

    private final DRes<List<DRes<SInt>>> secretBitsDef;

    private final BigInteger carryIn;

    private final boolean reverseSecretBits;

    /**
     * Constructs new {@link CarryOut}.
     *
     * @param clearBits clear bits
     * @param secretBits secret bits
     * @param carryIn an additional carry-in bit which we add to the least-significant bits of the
     * inputs
     * @param reverseSecretBits indicates whether secret bits need to be reverse (to account for
     * endianness)
     */
    public CarryOut(List<BigInteger> clearBits, DRes<List<DRes<SInt>>> secretBits, BigInteger carryIn, boolean reverseSecretBits) {
        this.secretBitsDef = secretBits;
        this.openBits = clearBits;
        this.carryIn = carryIn;
        this.reverseSecretBits = reverseSecretBits;
    }

    public CarryOut(List<BigInteger> clearBits, DRes<List<DRes<SInt>>> secretBits, BigInteger carryIn) {
        this(clearBits, secretBits, carryIn, false);
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
