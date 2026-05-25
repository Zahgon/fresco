package dk.alexandra.fresco.lib.common.compare.zerotest;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.MathUtils;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.logical.Logical;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import java.math.BigInteger;
import java.util.Collections;
import java.util.List;

public class ZeroTestLogRounds implements Computation<SInt, ProtocolBuilderNumeric> {

    // TODO add paper reference
    private final DRes<SInt> input;

    private final int maxBitlength;

    public ZeroTestLogRounds(DRes<SInt> input, int maxBitlength) {
        this.input = input;
        this.maxBitlength = maxBitlength;
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
