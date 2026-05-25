package dk.alexandra.fresco.lib.common.compare.lt;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.compare.Comparison;
import dk.alexandra.fresco.lib.common.compare.MiscBigIntegerGenerators;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import dk.alexandra.fresco.lib.common.math.integer.conditional.ConditionalSelect;
import java.math.BigInteger;
import java.util.List;

// Use LessThanZero instead
@Deprecated
public class LessThanOrEquals implements Computation<SInt, ProtocolBuilderNumeric> {

    // params etc
    private final int bitLength;

    private final int securityParameter;

    private final DRes<SInt> x;

    private final DRes<SInt> y;

    public LessThanOrEquals(int bitLength, int securityParameter, DRes<SInt> x, DRes<SInt> y) {
        this.bitLength = bitLength;
        this.securityParameter = securityParameter;
        this.x = x;
        this.y = y;
    }

    @SuppressWarnings("unchecked")
    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
