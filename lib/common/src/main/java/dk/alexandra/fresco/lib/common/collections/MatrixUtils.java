package dk.alexandra.fresco.lib.common.collections;

import dk.alexandra.fresco.framework.DRes;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MatrixUtils {

    /**
     * Unwraps raw rows and creates matrix.
     *
     * @param closedRows raw rows
     * @return matrix
     */
    public <T> Matrix<DRes<T>> unwrapRows(List<DRes<List<DRes<T>>>> closedRows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Unwraps inner values of matrix.
     *
     * @param mat the matrix to unwrap
     * @return unwrapper matrix
     */
    public <T> Matrix<T> unwrapMatrix(DRes<Matrix<DRes<T>>> mat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
