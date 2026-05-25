package dk.alexandra.fresco.lib.lp;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import dk.alexandra.fresco.lib.common.compare.Comparison;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.collections.Matrix;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class BlandEnteringVariable implements Computation<Pair<List<DRes<SInt>>, SInt>, ProtocolBuilderNumeric> {

    private final LPTableau tableau;

    private final Matrix<DRes<SInt>> updateMatrix;

    protected BlandEnteringVariable(LPTableau tableau, Matrix<DRes<SInt>> updateMatrix) {
        this.updateMatrix = updateMatrix;
        this.tableau = tableau;
    }

    @Override
    public DRes<Pair<List<DRes<SInt>>, SInt>> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
