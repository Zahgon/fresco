package dk.alexandra.fresco.lib.fixed.math;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.compare.Comparison;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import dk.alexandra.fresco.lib.fixed.AdvancedFixedNumeric;
import dk.alexandra.fresco.lib.fixed.FixedNumeric;
import dk.alexandra.fresco.lib.fixed.SFixed;
import dk.alexandra.fresco.lib.fixed.utils.MultiplyWithSInt;
import java.util.List;

/**
 * Compute 2 to a secret integer power <i>n</i> which may be negative. The absolute value
 * <i>abs(n)</i> should be smaller than the fixed point precision.
 */
public class TwoPower implements Computation<SFixed, ProtocolBuilderNumeric> {

    public final DRes<SInt> exponent;

    public TwoPower(DRes<SInt> exponent) {
        this.exponent = exponent;
    }

    private static int log2(double x) {
        return (int) Math.floor(Math.log(x) / Math.log(2));
    }

    @Override
    public DRes<SFixed> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
