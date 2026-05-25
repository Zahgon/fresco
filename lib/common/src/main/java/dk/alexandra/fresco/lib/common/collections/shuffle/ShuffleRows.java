package dk.alexandra.fresco.lib.common.collections.shuffle;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.collections.Collections;
import dk.alexandra.fresco.lib.common.collections.Matrix;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ShuffleRows implements Computation<Matrix<DRes<SInt>>, ProtocolBuilderNumeric> {

    final private DRes<Matrix<DRes<SInt>>> values;

    final private Random rand;

    ShuffleRows(DRes<Matrix<DRes<SInt>>> values, Random rand) {
        super();
        this.values = values;
        this.rand = rand;
    }

    public ShuffleRows(DRes<Matrix<DRes<SInt>>> values) {
        this(values, new SecureRandom());
    }

    private int[] getIdxPerm(int n) {
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            indices.add(i);
        }
        java.util.Collections.shuffle(indices, rand);
        int[] idxPerm = new int[indices.size()];
        for (int i = 0; i < indices.size(); i++) {
            idxPerm[indices.get(i)] = i;
        }
        return idxPerm;
    }

    @Override
    public DRes<Matrix<DRes<SInt>>> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class IterationState implements DRes<IterationState> {

        private final int round;

        private final DRes<Matrix<DRes<SInt>>> intermediate;

        private IterationState(int round, DRes<Matrix<DRes<SInt>>> intermediate) {
            this.round = round;
            this.intermediate = intermediate;
        }

        @Override
        public IterationState out() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
