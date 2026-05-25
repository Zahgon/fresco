package dk.alexandra.fresco.suite.dummy.arithmetic;

import dk.alexandra.fresco.framework.builder.numeric.field.FieldElement;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.value.SInt;

/**
 * Implements closing a value in the Dummy Arithmetic suite where all operations are done in the
 * clear. I.e., this really does nothing but send the open value to the other parties so they can
 * compute on it.
 */
public class DummyArithmeticCloseProtocol extends DummyArithmeticNativeProtocol<SInt> {

    private int targetId;

    private FieldElement open;

    private DummyArithmeticSInt closed;

    /**
     * Constructs a protocol to close an open value.
     *
     * @param open a computation output the value to close.
     * @param targetId id of the party supplying the open value.
     */
    public DummyArithmeticCloseProtocol(FieldElement open, int targetId) {
        this.targetId = targetId;
        this.open = open;
    }

    @Override
    public EvaluationStatus evaluate(int round, DummyArithmeticResourcePool rp, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SInt out() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
