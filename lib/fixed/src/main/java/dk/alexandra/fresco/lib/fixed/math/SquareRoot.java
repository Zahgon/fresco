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

/**
 * Compute the square root of a secret fixed value.
 */
public class SquareRoot implements Computation<SFixed, ProtocolBuilderNumeric> {

    private final DRes<SFixed> x;

    /**
     * p0132 from "Computer Approximations" by Hart et al. which approximates the square root on the
     * interval [0.5, 1].
     */
    private static final double[] POLYNOMIAL = new double[] { 0.22906994529, 1.300669049, -0.9093210498, 0.5010420763, -0.1214683824 };

    public SquareRoot(DRes<SFixed> x) {
        this.x = x;
    }

    @Override
    public DRes<SFixed> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
