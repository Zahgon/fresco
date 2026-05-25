package dk.alexandra.fresco.tools.ot.base;

import java.math.BigInteger;

public class BigIntElement implements InterfaceOtElement<BigIntElement> {

    private final BigInteger element;

    private final BigInteger dhModulus;

    private final int bitsize;

    public BigIntElement(BigInteger element, BigInteger dhModulus) {
        this.element = element;
        this.dhModulus = dhModulus;
        this.bitsize = dhModulus.subtract(BigInteger.ONE).bitLength();
    }

    @Override
    public byte[] toByteArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigIntElement groupOp(BigIntElement other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigIntElement inverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public //modPow in this case
    BigIntElement exponentiation(BigInteger n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
