package dk.alexandra.fresco.logging.binary;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.binary.Binary;
import dk.alexandra.fresco.framework.value.SBool;
import dk.alexandra.fresco.logging.PerformanceLogger;
import java.util.HashMap;
import java.util.Map;

public class BinaryLoggingDecorator implements PerformanceLogger, Binary {

    public static final String BINARY_BASIC_XOR = "XOR_COUNT";

    public static final String BINARY_BASIC_AND = "AND_COUNT";

    public static final String BINARY_BASIC_RANDOM = "RANDOM_BIT_COUNT";

    private long xorCount;

    private long andCount;

    private long randBitCount;

    private Binary delegate;

    public BinaryLoggingDecorator(Binary delegate) {
        this.delegate = delegate;
    }

    @Override
    public DRes<SBool> known(boolean known) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SBool> input(boolean in, int inputter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SBool> randomBit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<Boolean> open(DRes<SBool> toOpen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<Boolean> open(DRes<SBool> toOpen, int towardsPartyId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SBool> and(DRes<SBool> left, DRes<SBool> right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SBool> xor(DRes<SBool> left, DRes<SBool> right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SBool> not(DRes<SBool> in) {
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
