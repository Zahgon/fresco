package dk.alexandra.fresco.lib.common.collections;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.collections.io.CloseList;
import dk.alexandra.fresco.lib.common.collections.io.CloseMatrix;
import dk.alexandra.fresco.lib.common.collections.io.OpenList;
import dk.alexandra.fresco.lib.common.collections.io.OpenMatrix;
import dk.alexandra.fresco.lib.common.collections.io.OpenPair;
import dk.alexandra.fresco.lib.common.collections.io.OpenRowPair;
import dk.alexandra.fresco.lib.common.collections.permute.PermuteRows;
import dk.alexandra.fresco.lib.common.collections.shuffle.ShuffleRows;
import dk.alexandra.fresco.lib.common.collections.sort.OddEvenMerge;
import dk.alexandra.fresco.lib.common.math.integer.conditional.ConditionalSelectRow;
import dk.alexandra.fresco.lib.common.math.integer.conditional.SwapNeighborsIf;
import dk.alexandra.fresco.lib.common.math.integer.conditional.SwapRowsIf;
import dk.alexandra.fresco.lib.common.util.RowPairD;
import java.math.BigInteger;
import java.util.List;

public class DefaultCollections implements Collections {

    private final ProtocolBuilderNumeric builder;

    DefaultCollections(ProtocolBuilderNumeric builder) {
        this.builder = builder;
    }

    @Override
    public DRes<Pair<DRes<BigInteger>, DRes<BigInteger>>> openPair(DRes<Pair<DRes<SInt>, DRes<SInt>>> closedPair) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<RowPairD<BigInteger, BigInteger>> openRowPair(DRes<RowPairD<SInt, SInt>> closedPair) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<List<DRes<SInt>>> closeList(List<BigInteger> openList, int inputParty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<List<DRes<SInt>>> closeList(int numberOfInputs, int inputParty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends DRes<SInt>> DRes<List<DRes<BigInteger>>> openList(DRes<List<T>> closedList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<Matrix<DRes<SInt>>> closeMatrix(Matrix<BigInteger> openMatrix, int inputParty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<Matrix<DRes<SInt>>> closeMatrix(int h, int w, int inputParty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends DRes<SInt>> DRes<Matrix<DRes<BigInteger>>> openMatrix(DRes<Matrix<T>> closedMatrix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends DRes<SInt>> DRes<List<DRes<SInt>>> condSelect(DRes<SInt> condition, DRes<List<T>> left, DRes<List<T>> right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends DRes<SInt>> DRes<RowPairD<SInt, SInt>> swapIf(DRes<SInt> condition, DRes<List<T>> left, DRes<List<T>> right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends DRes<SInt>> DRes<Matrix<DRes<SInt>>> swapNeighborsIf(DRes<List<T>> conditions, DRes<Matrix<T>> rows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<Matrix<DRes<SInt>>> permute(DRes<Matrix<DRes<SInt>>> values, int[] idxPerm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<Matrix<DRes<SInt>>> permute(DRes<Matrix<DRes<SInt>>> values, int permProviderPid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<Matrix<DRes<SInt>>> shuffle(DRes<Matrix<DRes<SInt>>> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<List<Pair<DRes<SInt>, List<DRes<SInt>>>>> sort(List<Pair<DRes<SInt>, List<DRes<SInt>>>> input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
