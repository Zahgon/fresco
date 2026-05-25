package dk.alexandra.fresco.lib.common.compare.zerotest;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.compare.MiscBigIntegerGenerators;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Tests if a number of a maximum bitlength is actually 0 using a bruteforce technique. This is done
 * by breaking the number down into the bit representation, masking them and then opening each. We
 * then interpret each bit as points in a polynomial and evaluate it to get the result.
 */
public class ZeroTestBruteforce implements Computation<SInt, ProtocolBuilderNumeric> {

    private final int maxLength;

    private final DRes<SInt> input;

    public ZeroTestBruteforce(int maxLength, DRes<SInt> input) {
        this.maxLength = maxLength;
        this.input = input;
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
