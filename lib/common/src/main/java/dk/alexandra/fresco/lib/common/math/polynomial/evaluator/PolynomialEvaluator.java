package dk.alexandra.fresco.lib.common.math.polynomial.evaluator;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.math.polynomial.Polynomial;

/**
 * Evaluates a polynomial using Horner's method.
 */
public class PolynomialEvaluator implements Computation<SInt, ProtocolBuilderNumeric> {

    private final DRes<SInt> valueX;

    private final Polynomial polynomial;

    public PolynomialEvaluator(DRes<SInt> x, Polynomial p) {
        this.valueX = x;
        this.polynomial = p;
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
