package dk.alexandra.fresco.tools.ot.base;

import org.bouncycastle.math.ec.ECPoint;
import java.math.BigInteger;

/**
 * Needs the Bouncy Castle dependency from the OT pom.xml
 */
public class ECElement implements InterfaceOtElement<ECElement> {

    private final ECPoint point;

    public ECElement(ECPoint point) {
        this.point = point;
    }

    @Override
    public byte[] toByteArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ECElement groupOp(ECElement other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ECElement inverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ECElement exponentiation(BigInteger n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
