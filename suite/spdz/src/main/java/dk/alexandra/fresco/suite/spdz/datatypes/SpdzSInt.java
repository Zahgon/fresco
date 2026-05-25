package dk.alexandra.fresco.suite.spdz.datatypes;

import dk.alexandra.fresco.framework.builder.numeric.field.FieldElement;
import dk.alexandra.fresco.framework.network.serializers.ByteSerializer;
import dk.alexandra.fresco.framework.value.SInt;
import java.io.Serializable;

/**
 * Spdz-specific representation of a secret integer.
 */
public class SpdzSInt implements SInt, Serializable {

    private static final long serialVersionUID = 8828769687281856043L;

    private final FieldElement share;

    private final FieldElement mac;

    /**
     * Create a SpdzSInt containing a share, mac and modulus.
     *
     * @param share The share
     * @param mac The mac
     */
    public SpdzSInt(FieldElement share, FieldElement mac) {
        this.share = share;
        this.mac = mac;
    }

    public FieldElement getShare() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FieldElement getMac() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds two {@link SpdzSInt} instances.
     *
     * @param e The value to add
     * @return The sum
     */
    public SpdzSInt add(SpdzSInt e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add a public value to this {@link SpdzSInt}.
     *
     * @param e The value to add
     * @param id The party id (used to determine if this call was made by party 1 or not)
     * @return The sum
     */
    public SpdzSInt add(SpdzSInt e, int id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Subtract a {@link SpdzSInt} from this value.
     *
     * @param e The value to subtract
     * @return The difference
     */
    public SpdzSInt subtract(SpdzSInt e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Multiply this {@link SpdzSInt} with a constant.
     *
     * @param c The constant to multiply
     * @return The product
     */
    public SpdzSInt multiply(FieldElement c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SInt out() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] serializeShare(ByteSerializer<FieldElement> serializer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
