package dk.alexandra.fresco.suite.dummy.bool;

import dk.alexandra.fresco.framework.value.SBool;

/**
 * Implements {@link SBool} for the Dummy Boolean suite.
 *
 * <p>
 * As the Dummy Boolean suite does not do actual MPC, but does all work locally, this is just a
 * wrapper around the {@link Boolean} class.
 * </p>
 */
public class DummyBooleanSBool implements SBool {

    private final boolean value;

    /**
     * Constructs an SBool with a given value.
     *
     * @param value the given value
     */
    public DummyBooleanSBool(boolean value) {
        this.value = value;
    }

    /**
     * Gets the value of this SBool.
     *
     * @return the value
     */
    public Boolean getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SBool out() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
