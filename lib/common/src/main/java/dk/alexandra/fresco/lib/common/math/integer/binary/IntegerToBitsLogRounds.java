package dk.alexandra.fresco.lib.common.math.integer.binary;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import dk.alexandra.fresco.lib.common.math.integer.mod.Mod2m;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Converts a number to its bit representation.
 */
public class IntegerToBitsLogRounds implements Computation<List<DRes<SInt>>, ProtocolBuilderNumeric> {

    private final DRes<SInt> input;

    private final int bits;

    private final boolean inputBitLengthBounded;

    /**
     * Compute the first <i>m</i> bits of the input.
     *
     * @param input The input
     * @param m     The number of bits
     */
    public IntegerToBitsLogRounds(DRes<SInt> input, int m) {
        this(input, m, true);
    }

    /**
     * Compute the first <i>m</i> bits of the input. If <i>inputBitLengthBounded</i> is set to
     * <i>false</i>, the input need have bitlength at most <i>m</i> for the computation to return the
     * correct result.
     *
     * @param input                 The input
     * @param m                     Number of bits to compute
     * @param inputBitLengthBounded Should
     */
    private IntegerToBitsLogRounds(DRes<SInt> input, int m, boolean inputBitLengthBounded) {
        this.input = input;
        this.bits = m;
        this.inputBitLengthBounded = inputBitLengthBounded;
    }

    @Override
    public DRes<List<DRes<SInt>>> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
