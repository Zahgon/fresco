package dk.alexandra.fresco.lib.common.compare.bool.eq;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.binary.ProtocolBuilderBinary;
import dk.alexandra.fresco.framework.value.SBool;
import dk.alexandra.fresco.lib.common.math.AdvancedBinary;
import java.util.ArrayList;
import java.util.List;

/**
 * Does a simple compare like this: out = (a1 XNOR b1) AND (a2 XNOR b2) AND (a3 XNOR b3) AND ...
 *
 * <p>The XNORs are done in parallel and the ANDs are done by a log-depth tree structured protocol.
 */
public class BinaryEquality implements Computation<SBool, ProtocolBuilderBinary> {

    private List<DRes<SBool>> inLeft;

    private List<DRes<SBool>> inRight;

    private final int length;

    public BinaryEquality(List<DRes<SBool>> inLeft, List<DRes<SBool>> inRight) {
        this.inLeft = inLeft;
        this.inRight = inRight;
        if (inLeft.size() != inRight.size()) {
            throw new IllegalArgumentException("Binary strings must be of equal length");
        }
        this.length = inLeft.size();
    }

    @Override
    public DRes<SBool> buildComputation(ProtocolBuilderBinary builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class IterationState implements DRes<IterationState> {

        private int round;

        private final DRes<List<DRes<SBool>>> value;

        private IterationState(int round, DRes<List<DRes<SBool>>> value) {
            this.round = round;
            this.value = value;
        }

        @Override
        public IterationState out() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
