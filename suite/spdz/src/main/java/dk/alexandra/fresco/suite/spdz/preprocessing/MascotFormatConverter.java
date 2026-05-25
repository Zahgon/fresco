package dk.alexandra.fresco.suite.spdz.preprocessing;

import dk.alexandra.fresco.framework.builder.numeric.field.FieldElement;
import dk.alexandra.fresco.suite.spdz.datatypes.SpdzInputMask;
import dk.alexandra.fresco.suite.spdz.datatypes.SpdzSInt;
import dk.alexandra.fresco.suite.spdz.datatypes.SpdzTriple;
import dk.alexandra.fresco.tools.mascot.field.AuthenticatedElement;
import dk.alexandra.fresco.tools.mascot.field.InputMask;
import dk.alexandra.fresco.tools.mascot.field.MultiplicationTriple;

public class MascotFormatConverter {

    private MascotFormatConverter() {
    }

    /**
     * Converts single {@link AuthenticatedElement} to {@link SpdzSInt}.
     *
     * @param element authenticated element
     * @return spdz element
     */
    public static SpdzSInt toSpdzSInt(AuthenticatedElement element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts single {@link MultiplicationTriple} to {@link SpdzTriple}.
     *
     * @param triple triple to convert
     * @return converted triple
     */
    public static SpdzTriple toSpdzTriple(MultiplicationTriple triple) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts single {@link InputMask} to {@link SpdzInputMask}.
     *
     * @param mask to convert
     * @return converted mask
     */
    public static SpdzInputMask toSpdzInputMask(InputMask mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
