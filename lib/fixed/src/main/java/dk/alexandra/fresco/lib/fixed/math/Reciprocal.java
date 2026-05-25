package dk.alexandra.fresco.lib.fixed.math;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.fixed.AdvancedFixedNumeric;
import dk.alexandra.fresco.lib.fixed.FixedNumeric;
import dk.alexandra.fresco.lib.fixed.SFixed;
import dk.alexandra.fresco.lib.fixed.utils.MultiplyWithSInt;

/**
 * Compute the reciprocal of a secret fixed value.
 */
public class Reciprocal implements Computation<SFixed, ProtocolBuilderNumeric> {

    private final DRes<SFixed> x;

    public Reciprocal(DRes<SFixed> x) {
        this.x = x;
    }

    private static double log(double x, double base) {
        return Math.log(x) / Math.log(base);
    }

    @Override
    public DRes<SFixed> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
