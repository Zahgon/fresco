package dk.alexandra.fresco.lib.common.compare;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.numeric.BuilderFactoryNumeric;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.compare.lt.BitLessThanOpen;
import dk.alexandra.fresco.lib.common.compare.lt.Carry;
import dk.alexandra.fresco.lib.common.compare.lt.LessThanOrEquals;
import dk.alexandra.fresco.lib.common.compare.lt.LessThanZero;
import dk.alexandra.fresco.lib.common.compare.min.ArgMin;
import dk.alexandra.fresco.lib.common.compare.zerotest.ZeroTestConstRounds;
import dk.alexandra.fresco.lib.common.compare.zerotest.ZeroTestLogRounds;
import dk.alexandra.fresco.lib.common.util.SIntPair;
import java.math.BigInteger;
import java.util.List;

/**
 * Default way of producing the protocols within the interface. This default class can be
 * overwritten when implementing {@link BuilderFactoryNumeric} if the protocol suite has a better
 * and more efficient way of constructing the protocols.
 */
public class DefaultComparison implements Comparison {

    // Security parameter used by protocols using rightshifts and/or additive masks.
    private final int magicSecureNumber = 60;

    private final int maxBitLength;

    private final ProtocolBuilderNumeric builder;

    DefaultComparison(ProtocolBuilderNumeric builder) {
        this.maxBitLength = builder.getBasicNumericContext().getMaxBitLength();
        this.builder = builder;
    }

    @Override
    public DRes<SInt> compareLEQLong(DRes<SInt> x, DRes<SInt> y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> equals(DRes<SInt> x, DRes<SInt> y, int bitlength, Algorithm algorithm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> equals(DRes<SInt> x, DRes<SInt> y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> compareLEQ(DRes<SInt> x, DRes<SInt> y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> compareLT(DRes<SInt> x, DRes<SInt> y, int bitlength, Algorithm algorithm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> compareLT(DRes<SInt> x, DRes<SInt> y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> compareLTBits(BigInteger openValue, DRes<List<DRes<SInt>>> secretBits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> sign(DRes<SInt> x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> compareZero(DRes<SInt> x, int bitlength, Algorithm algorithm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<Pair<List<DRes<SInt>>, SInt>> argMin(List<DRes<SInt>> xs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
