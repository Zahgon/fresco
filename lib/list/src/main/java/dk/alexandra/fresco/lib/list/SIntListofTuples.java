package dk.alexandra.fresco.lib.list;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.value.SInt;
import java.util.ArrayList;
import java.util.List;

/**
 * Container for a tuple of data points and the duplicate indicators.
 */
public class SIntListofTuples {

    private List<List<DRes<SInt>>> theData = new ArrayList<>();

    private List<DRes<SInt>> duplicateP = new ArrayList<>();

    /**
     * id is first element in tuple.
     */
    public final int rowWidth;

    /**
     * @param row the data values (and id in first column)
     * @param falseValue an Sint representing zero, to mark the row as non-duplicate.
     */
    public SIntListofTuples add(List<DRes<SInt>> row, DRes<SInt> falseValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DRes<SInt> getId(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SIntListofTuples(int rowWidth) {
        this.rowWidth = rowWidth;
    }

    public void setDuplicate(int index, DRes<SInt> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DRes<SInt> getDuplicate(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
