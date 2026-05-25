package dk.alexandra.fresco.lib.statistics;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.collections.Matrix;
import dk.alexandra.fresco.lib.lp.LPTableau;
import java.util.List;

public class SimpleLPPrefix {

    private final Matrix<DRes<SInt>> updateMatrix;

    private final LPTableau tableau;

    private final DRes<SInt> pivot;

    private final List<DRes<SInt>> basis;

    public SimpleLPPrefix(Matrix<DRes<SInt>> updateMatrix, LPTableau tableau, DRes<SInt> pivot, List<DRes<SInt>> basis) {
        this.updateMatrix = updateMatrix;
        this.tableau = tableau;
        this.pivot = pivot;
        this.basis = basis;
    }

    public LPTableau getTableau() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Matrix<DRes<SInt>> getUpdateMatrix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DRes<SInt> getPivot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<DRes<SInt>> getBasis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
