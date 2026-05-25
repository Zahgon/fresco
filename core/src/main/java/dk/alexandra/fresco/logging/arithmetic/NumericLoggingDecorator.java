package dk.alexandra.fresco.logging.arithmetic;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.logging.PerformanceLogger;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

public class NumericLoggingDecorator implements Numeric, PerformanceLogger {

    public static final String ARITHMETIC_BASIC_MULT = "MULT_COUNT";

    public static final String ARITHMETIC_BASIC_ADD = "ADD_COUNT";

    public static final String ARITHMETIC_BASIC_SUB = "SUB_COUNT";

    public static final String ARITHMETIC_BASIC_BIT = "BIT_COUNT";

    public static final String ARITHMETIC_BASIC_RAND = "RANDOM_ELEMENT_COUNT";

    private Numeric delegate;

    private long addCount;

    private long subCount;

    private long bitCount;

    private long randElmCount;

    private long multCount;

    public NumericLoggingDecorator(Numeric delegate) {
        super();
        this.delegate = delegate;
    }

    @Override
    public DRes<SInt> add(DRes<SInt> a, DRes<SInt> b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> add(BigInteger a, DRes<SInt> b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> sub(DRes<SInt> a, DRes<SInt> b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> sub(BigInteger a, DRes<SInt> b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> sub(DRes<SInt> a, BigInteger b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> mult(DRes<SInt> a, DRes<SInt> b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> mult(BigInteger a, DRes<SInt> b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> randomBit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> randomElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> known(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> input(BigInteger value, int inputParty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<BigInteger> open(DRes<SInt> secretShare) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<BigInteger> open(DRes<SInt> secretShare, int outputParty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Long> getLoggedValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
