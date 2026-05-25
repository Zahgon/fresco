package dk.alexandra.fresco.suite.tinytables.datatypes;

import java.io.Serializable;

public class TinyTablesTriple implements Serializable {

    private static final long serialVersionUID = 7661693903147118861L;

    private static final TinyTablesTriple trip0 = new TinyTablesTriple(false, false, false);

    private static final TinyTablesTriple trip1 = new TinyTablesTriple(false, false, true);

    private static final TinyTablesTriple trip2 = new TinyTablesTriple(false, true, false);

    private static final TinyTablesTriple trip3 = new TinyTablesTriple(false, true, true);

    private static final TinyTablesTriple trip4 = new TinyTablesTriple(true, false, false);

    private static final TinyTablesTriple trip5 = new TinyTablesTriple(true, false, true);

    private static final TinyTablesTriple trip6 = new TinyTablesTriple(true, true, false);

    private static final TinyTablesTriple trip7 = new TinyTablesTriple(true, true, true);

    private static final TinyTablesTriple[] trips = new TinyTablesTriple[] { trip0, trip1, trip2, trip3, trip4, trip5, trip6, trip7 };

    private final TinyTablesElement elementA;

    private final TinyTablesElement elementB;

    private final TinyTablesElement elementC;

    /**
     * Factory method for TinyTablesTriple.
     *
     * @param shareA the value of the first part of the element
     * @param shareB the value of the second part of the element
     * @param shareC the value of the third part of the element
     * @return
     */
    public static TinyTablesTriple fromShares(boolean shareA, boolean shareB, boolean shareC) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TinyTablesTriple(TinyTablesElement a, TinyTablesElement b, TinyTablesElement c) {
        this.elementA = a;
        this.elementB = b;
        this.elementC = c;
    }

    private TinyTablesTriple(boolean a, boolean b, boolean c) {
        this(TinyTablesElement.getInstance(a), TinyTablesElement.getInstance(b), TinyTablesElement.getInstance(c));
    }

    public TinyTablesElement getA() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TinyTablesElement getB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TinyTablesElement getC() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
