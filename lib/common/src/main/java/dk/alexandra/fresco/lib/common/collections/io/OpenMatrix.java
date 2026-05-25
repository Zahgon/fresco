package dk.alexandra.fresco.lib.common.collections.io;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.ComputationParallel;
import dk.alexandra.fresco.lib.common.collections.Collections;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.collections.Matrix;
import dk.alexandra.fresco.lib.common.collections.MatrixUtils;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class OpenMatrix<T extends DRes<SInt>> implements ComputationParallel<Matrix<DRes<BigInteger>>, ProtocolBuilderNumeric> {

    private final DRes<Matrix<T>> closedMatrix;

    public OpenMatrix(DRes<Matrix<T>> closedMatrix) {
        this.closedMatrix = closedMatrix;
    }

    @Override
    public DRes<Matrix<DRes<BigInteger>>> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
