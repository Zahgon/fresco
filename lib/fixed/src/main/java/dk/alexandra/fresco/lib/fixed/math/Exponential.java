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
 * Compute the exponential function of a secret fixed value.
 */
public class Exponential implements Computation<SFixed, ProtocolBuilderNumeric> {

    private final DRes<SFixed> x;

    /**
     * p1045 from "Computer Approximations" by Hart et al. which approximates x -> 2^x on the interval
     * [0, 1].
     */
    private static final double[] POLYNOMIAL = new double[] { 0.1000000077443021686e1, 0.693147180426163827795756e0, 0.24022651071017064605384e0, .55504068620466379157744e-1, 0.9618341225880462374977e-2, 0.1332730359281437819329e-2, 0.155107460590052573978e-3, 0.14197847399765606711e-4, 0.1863347724137967076e-5 };

    public Exponential(DRes<SFixed> x) {
        this.x = x;
    }

    @Override
    public DRes<SFixed> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
