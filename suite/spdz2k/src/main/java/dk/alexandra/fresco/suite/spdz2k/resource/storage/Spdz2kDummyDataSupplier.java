package dk.alexandra.fresco.suite.spdz2k.resource.storage;

import dk.alexandra.fresco.framework.util.ArithmeticDummyDataSupplier;
import dk.alexandra.fresco.framework.util.MultiplicationTripleShares;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.suite.spdz2k.datatypes.CompUInt;
import dk.alexandra.fresco.suite.spdz2k.datatypes.CompUIntFactory;
import dk.alexandra.fresco.suite.spdz2k.datatypes.Spdz2kInputMask;
import dk.alexandra.fresco.suite.spdz2k.datatypes.Spdz2kSInt;
import dk.alexandra.fresco.suite.spdz2k.datatypes.Spdz2kTriple;
import java.math.BigInteger;

/**
 * Insecure implementation of {@link Spdz2kDataSupplier}. <p>This class deterministically generates
 * pre-processing material for each party and can therefore not be used in production.</p>
 */
public class Spdz2kDummyDataSupplier<PlainT extends CompUInt<?, ?, PlainT>> implements Spdz2kDataSupplier<PlainT> {

    private final int myId;

    private final ArithmeticDummyDataSupplier supplier;

    private final PlainT secretSharedKey;

    private final CompUIntFactory<PlainT> factory;

    public Spdz2kDummyDataSupplier(int myId, int noOfParties, PlainT secretSharedKey, CompUIntFactory<PlainT> factory) {
        this.myId = myId;
        this.secretSharedKey = secretSharedKey;
        this.factory = factory;
        this.supplier = new ArithmeticDummyDataSupplier(myId, noOfParties, BigInteger.ONE.shiftLeft(factory.getCompositeBitLength()));
    }

    @Override
    public Spdz2kTriple<PlainT> getNextTripleShares() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spdz2kInputMask<PlainT> getNextInputMask(int towardPlayerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spdz2kSInt<PlainT> getNextBitShare() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PlainT getSecretSharedKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spdz2kSInt<PlainT> getNextRandomElementShare() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Spdz2kSInt<PlainT> toSpdz2kSInt(Pair<BigInteger, BigInteger> raw) {
        PlainT openValue = factory.createElement(raw.getFirst());
        PlainT share = factory.createElement(raw.getSecond());
        PlainT macShare = openValue.multiply(secretSharedKey);
        return new Spdz2kSInt<>(share, macShare);
    }
}
