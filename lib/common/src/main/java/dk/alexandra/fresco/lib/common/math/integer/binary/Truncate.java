package dk.alexandra.fresco.lib.common.math.integer.binary;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric.RandomAdditiveMask;
import java.math.BigInteger;

/**
 * Returns a number which is approximately the input shifted a number of positions to the right. The
 * result will be one larger than the exact result with some non-negligible probability. If you need
 * the exact result you need to use {@link RightShift} instead, but this will be at a significant
 * performance cost.
 * <p>
 * The protocol is similar to protocol 3.1 in Catrina O., Saxena A. (2010) Secure Computation with
 * Fixed-Point Numbers. In: Sion R. (eds) Financial Cryptography and Data Security. FC 2010. Lecture
 * Notes in Computer Science, vol 6052. Springer, Berlin, Heidelberg.
 */
public class Truncate implements Computation<SInt, ProtocolBuilderNumeric> {

    // Input
    private final DRes<SInt> input;

    private final int shifts;

    private final int maxBitLength;

    public Truncate(DRes<SInt> input, int shifts, int maxBitLength) {
        this.input = input;
        this.maxBitLength = maxBitLength;
        this.shifts = shifts;
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
