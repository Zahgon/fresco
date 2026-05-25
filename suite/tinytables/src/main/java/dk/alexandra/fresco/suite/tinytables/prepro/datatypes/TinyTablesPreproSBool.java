package dk.alexandra.fresco.suite.tinytables.prepro.datatypes;

import dk.alexandra.fresco.framework.value.SBool;
import dk.alexandra.fresco.suite.tinytables.datatypes.TinyTablesElement;

/**
 * This class represents a masked boolean value in the preprocessing phase of the TinyTables
 * protocol suite. Note that in the preprocessing phase, no values are assigned to the wires, so
 * this class only handles the players share of the masking parameter of the wire.
 */
public class TinyTablesPreproSBool implements SBool {

    // Additive share of mask of this SBool
    private final TinyTablesElement value;

    public TinyTablesPreproSBool(TinyTablesElement value) {
        this.value = value;
    }

    /**
     * Get this players share of the mask <i>r</i> of the wire this SBool corresponds to.
     */
    public TinyTablesElement getValue() {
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
}
