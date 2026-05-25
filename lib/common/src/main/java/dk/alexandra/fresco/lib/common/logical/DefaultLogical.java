package dk.alexandra.fresco.lib.common.logical;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.stream.Collectors;

/**
 * Default implementation of {@link Logical}, expressing logical operations via arithmetic.
 */
public class DefaultLogical implements Logical {

    protected final ProtocolBuilderNumeric builder;

    DefaultLogical(ProtocolBuilderNumeric builder) {
        this.builder = builder;
    }

    @Override
    public DRes<SInt> and(DRes<SInt> bitA, DRes<SInt> bitB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> or(DRes<SInt> bitA, DRes<SInt> bitB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> halfOr(DRes<SInt> bitA, DRes<SInt> bitB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> xor(DRes<SInt> bitA, DRes<SInt> bitB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> andKnown(BigInteger knownBit, DRes<SInt> secretBit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> xorKnown(BigInteger knownBit, DRes<SInt> secretBit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> not(DRes<SInt> secretBit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<BigInteger> openAsBit(DRes<SInt> secretBit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<List<DRes<BigInteger>>> openAsBits(DRes<List<DRes<SInt>>> secretBits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<List<DRes<SInt>>> batchedNot(DRes<List<DRes<SInt>>> bits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private DRes<List<DRes<SInt>>> pairWise(DRes<List<DRes<SInt>>> bitsA, DRes<List<DRes<SInt>>> bitsB, BiFunction<DRes<SInt>, DRes<SInt>, DRes<SInt>> op) {
        List<DRes<SInt>> leftOut = bitsB.out();
        List<DRes<SInt>> rightOut = bitsA.out();
        List<DRes<SInt>> resultBits = new ArrayList<>(leftOut.size());
        for (int i = 0; i < leftOut.size(); i++) {
            DRes<SInt> leftBit = leftOut.get(i);
            DRes<SInt> rightBit = rightOut.get(i);
            DRes<SInt> resultBit = op.apply(leftBit, rightBit);
            resultBits.add(resultBit);
        }
        return DRes.of(resultBits);
    }

    private DRes<List<DRes<SInt>>> pairWiseKnown(List<BigInteger> knownOut, DRes<List<DRes<SInt>>> secretBits, BiFunction<BigInteger, DRes<SInt>, DRes<SInt>> op) {
        List<DRes<SInt>> secretOut = secretBits.out();
        List<DRes<SInt>> resultBits = new ArrayList<>(secretOut.size());
        for (int i = 0; i < secretOut.size(); i++) {
            DRes<SInt> secretBit = secretOut.get(i);
            BigInteger knownBit = knownOut.get(i);
            DRes<SInt> resultBit = op.apply(knownBit, secretBit);
            resultBits.add(resultBit);
        }
        return DRes.of(resultBits);
    }

    @Override
    public DRes<List<DRes<SInt>>> pairWiseXorKnown(List<BigInteger> knownBits, DRes<List<DRes<SInt>>> secretBits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<List<DRes<SInt>>> pairWiseAndKnown(List<BigInteger> knownBits, DRes<List<DRes<SInt>>> secretBits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<List<DRes<SInt>>> pairWiseAnd(DRes<List<DRes<SInt>>> bitsA, DRes<List<DRes<SInt>>> bitsB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<List<DRes<SInt>>> pairWiseOr(DRes<List<DRes<SInt>>> bitsA, DRes<List<DRes<SInt>>> bitsB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<List<DRes<SInt>>> pairWiseXor(DRes<List<DRes<SInt>>> bitsA, DRes<List<DRes<SInt>>> bitsB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> orOfList(DRes<List<DRes<SInt>>> bits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<List<DRes<SInt>>> orNeighbors(List<DRes<SInt>> bits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
