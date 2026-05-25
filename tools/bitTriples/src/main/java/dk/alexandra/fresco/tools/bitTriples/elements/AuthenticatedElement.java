package dk.alexandra.fresco.tools.bitTriples.elements;

import dk.alexandra.fresco.framework.util.StrictBitVector;

public class AuthenticatedElement {

    private final boolean bit;

    private final StrictBitVector mac;

    /**
     * Creates new authenticated element.
     *
     * @param share this party's share
     * @param mac this party's share of the mac
     */
    public AuthenticatedElement(boolean share, StrictBitVector mac) {
        this.bit = share;
        this.mac = mac;
    }

    /**
     * Adds other to this and returns result.
     *
     * @param other value to be added
     * @return sum
     */
    public AuthenticatedElement xor(AuthenticatedElement other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds other to this and returns result.
     *
     * @return sum
     */
    public AuthenticatedElement and(boolean bool) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StrictBitVector getMac() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getBit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
