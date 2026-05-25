package dk.alexandra.fresco.lib.lp;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.collections.Matrix;
import dk.alexandra.fresco.lib.common.math.integer.min.Minimum;
import java.util.ArrayList;
import java.util.List;

public class EnteringVariable implements Computation<Pair<List<DRes<SInt>>, SInt>, ProtocolBuilderNumeric> {

    private final LPTableau tableau;

    private final Matrix<DRes<SInt>> updateMatrix;

    /**
     * Creates an entering variable computation.
     *
     * @param tableau      an (m + 1)x(n + m + 1) tableau
     * @param updateMatrix an (m + 1)x(m + 1) update matrix, multiplying the tableau on the left with
     */
    protected EnteringVariable(LPTableau tableau, Matrix<DRes<SInt>> updateMatrix) {
        this.updateMatrix = updateMatrix;
        this.tableau = tableau;
    }

    @Override
    public DRes<Pair<List<DRes<SInt>>, SInt>> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
