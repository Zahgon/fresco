package dk.alexandra.fresco.lib.lp;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import dk.alexandra.fresco.lib.common.compare.Comparison;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.collections.Matrix;
import dk.alexandra.fresco.lib.common.compare.eq.FracEq;
import dk.alexandra.fresco.lib.common.math.integer.conditional.ConditionalSelect;
import dk.alexandra.fresco.lib.lp.ExitingVariable.ExitingVariableOutput;
import dk.alexandra.fresco.lib.common.math.integer.min.MinInfFrac;
import dk.alexandra.fresco.lib.common.math.integer.min.Minimum;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ExitingVariable implements Computation<ExitingVariableOutput, ProtocolBuilderNumeric> {

    private final LPTableau tableau;

    private final Matrix<DRes<SInt>> updateMatrix;

    private final List<DRes<SInt>> enteringIndex;

    private final List<DRes<SInt>> basis;

    protected ExitingVariable(LPTableau tableau, Matrix<DRes<SInt>> updateMatrix, List<DRes<SInt>> enteringIndex, List<DRes<SInt>> basis) {
        this.basis = basis;
        this.tableau = tableau;
        this.updateMatrix = updateMatrix;
        this.enteringIndex = enteringIndex;
    }

    @Override
    public DRes<ExitingVariableOutput> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class ExitingVariableOutput {

        final ArrayList<DRes<SInt>> exitingIndex;

        final ArrayList<DRes<SInt>> updateColumn;

        final DRes<SInt> pivot;

        public ExitingVariableOutput(ArrayList<DRes<SInt>> exitingIndex, ArrayList<DRes<SInt>> updateColumn, DRes<SInt> pivot) {
            this.exitingIndex = exitingIndex;
            this.updateColumn = updateColumn;
            this.pivot = pivot;
        }
    }
}
