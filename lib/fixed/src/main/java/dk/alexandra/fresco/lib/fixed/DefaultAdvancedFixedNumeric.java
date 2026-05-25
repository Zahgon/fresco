package dk.alexandra.fresco.lib.fixed;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.lib.common.compare.Comparison;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric.RandomAdditiveMask;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.fixed.utils.FixedCondSelect;
import dk.alexandra.fresco.lib.fixed.math.Exponential;
import dk.alexandra.fresco.lib.fixed.math.Logarithm;
import dk.alexandra.fresco.lib.fixed.math.PolynomialEvaluation;
import dk.alexandra.fresco.lib.fixed.math.Reciprocal;
import dk.alexandra.fresco.lib.fixed.math.SquareRoot;
import dk.alexandra.fresco.lib.fixed.math.TwoPower;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DefaultAdvancedFixedNumeric implements AdvancedFixedNumeric {

    private final ProtocolBuilderNumeric builder;

    DefaultAdvancedFixedNumeric(ProtocolBuilderNumeric builder) {
        this.builder = builder;
    }

    @Override
    public DRes<SFixed> random() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<Pair<DRes<SFixed>, DRes<SInt>>> normalize(DRes<SFixed> x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SFixed> condSelect(DRes<SInt> condition, DRes<SFixed> first, DRes<SFixed> second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> floor(DRes<SFixed> x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> sign(DRes<SFixed> x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SFixed> innerProduct(List<DRes<SFixed>> a, List<DRes<SFixed>> b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DRes<SFixed> innerProductWithPublicPart(List<BigDecimal> a, List<DRes<SFixed>> b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SFixed> sum(List<DRes<SFixed>> input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SFixed> exp(DRes<SFixed> x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SFixed> log(DRes<SFixed> x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SFixed> reciprocal(DRes<SFixed> x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SFixed> sqrt(DRes<SFixed> x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SFixed> twoPower(DRes<SInt> x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SFixed> polynomialEvalutation(DRes<SFixed> input, double... polynomial) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
