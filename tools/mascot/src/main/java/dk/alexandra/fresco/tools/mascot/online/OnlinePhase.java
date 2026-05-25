package dk.alexandra.fresco.tools.mascot.online;

import dk.alexandra.fresco.framework.builder.numeric.field.FieldElement;
import dk.alexandra.fresco.tools.mascot.MascotResourcePool;
import dk.alexandra.fresco.tools.mascot.elgen.ElementGeneration;
import dk.alexandra.fresco.tools.mascot.field.AuthenticatedElement;
import dk.alexandra.fresco.tools.mascot.field.MultiplicationTriple;
import dk.alexandra.fresco.tools.mascot.triple.TripleGeneration;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

/**
 * This class contains subset of the online SPDZ protocols. including the online multiplication
 * protocol. <p>This functionality is needed in the offline for generating random bits as
 * pre-processed material but may also be used as a light-weight online SPDZ runtime.</p>
 */
public class OnlinePhase {

    private final TripleGeneration tripleGeneration;

    private final ElementGeneration elementGeneration;

    private final FieldElement macKeyShare;

    private final OpenedValueStore openedValueStore;

    private final MascotResourcePool resourcePool;

    /**
     * Creates new {@link OnlinePhase}.
     */
    public OnlinePhase(MascotResourcePool resourcePool, TripleGeneration tripleGeneration, ElementGeneration elementGeneration, FieldElement macKeyShare) {
        this.resourcePool = resourcePool;
        this.tripleGeneration = tripleGeneration;
        this.elementGeneration = elementGeneration;
        this.macKeyShare = macKeyShare;
        this.openedValueStore = new OpenedValueStore();
    }

    /**
     * Performs an "online" multiplication protocol, i.e., computes authenticated products of left and
     * right factors.
     *
     * @param leftFactors left factors
     * @param rightFactors right factors
     * @return authenticated products
     */
    public List<AuthenticatedElement> multiply(List<AuthenticatedElement> leftFactors, List<AuthenticatedElement> rightFactors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Runs open protocol and stores all opened values along with the macs for later validation.
     */
    public List<FieldElement> open(List<AuthenticatedElement> closed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Manual way to initialize mac check on all unchecked values opened so far.
     */
    public void triggerMacCheck() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A class that stores all opened values along with their macs and runs mac checks when required.
     */
    private class OpenedValueStore {

        private final List<AuthenticatedElement> sharesWithMacs;

        private final List<FieldElement> openedValues;

        OpenedValueStore() {
            this.sharesWithMacs = new ArrayList<>();
            this.openedValues = new ArrayList<>();
        }

        void addValues(List<AuthenticatedElement> newSharesWithMacs, List<FieldElement> newOpenedValues) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void checkAllAndClear(BiConsumer<List<AuthenticatedElement>, List<FieldElement>> checker) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
