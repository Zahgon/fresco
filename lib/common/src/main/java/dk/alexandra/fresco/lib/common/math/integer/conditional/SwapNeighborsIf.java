package dk.alexandra.fresco.lib.common.math.integer.conditional;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.ComputationParallel;
import dk.alexandra.fresco.lib.common.collections.Collections;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.collections.Matrix;
import dk.alexandra.fresco.lib.common.util.RowPairD;
import java.util.ArrayList;
import java.util.List;

/**
 * Swaps neighboring rows in a matrix depending on the swapping bits. Swaps are potentially done
 * between rows <code>i</code> and <code>i+1</code> for all even <code>i</code>.
 */
public class SwapNeighborsIf<T extends DRes<SInt>> implements ComputationParallel<Matrix<DRes<SInt>>, ProtocolBuilderNumeric> {

    private final DRes<List<T>> conditions;

    private final DRes<Matrix<T>> rows;

    public SwapNeighborsIf(DRes<List<T>> swappers, DRes<Matrix<T>> rows) {
        this.conditions = swappers;
        this.rows = rows;
    }

    @Override
    public DRes<Matrix<DRes<SInt>>> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
