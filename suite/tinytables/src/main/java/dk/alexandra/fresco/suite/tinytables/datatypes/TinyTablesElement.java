package dk.alexandra.fresco.suite.tinytables.datatypes;

import dk.alexandra.fresco.framework.util.Pair;
import java.io.Serializable;
import java.util.List;

/**
 * Instances of this class represents an additive share of a boolean value.
 */
public class TinyTablesElement implements Serializable {

    /**
     */
    private static final long serialVersionUID = 6089268176798696542L;

    private final boolean share;

    private static final TinyTablesElement TRUE = new TinyTablesElement(true);

    private static final TinyTablesElement FALSE = new TinyTablesElement(false);

    private TinyTablesElement(boolean share) {
        this.share = share;
    }

    public boolean getShare() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean open(List<TinyTablesElement> allShares) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a share of <i>a + b</i> assuming that the given parameter
     * represents a share of <i>a</i>.
     *
     * @param b
     * @return
     */
    public TinyTablesElement add(TinyTablesElement b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a share of this with a known boolean s.
     *
     * @param s
     * @return
     */
    public TinyTablesElement multiply(boolean s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TinyTablesElement not(int playerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Flips this share. Note that if both (or more precisely, an even number
     * of) parties does this, the shared value is not changed.
     *
     * @return
     */
    public TinyTablesElement flip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Perform the first round of a multiplication of two additively shared
     * values (this and other). A {@link TinyTablesTriple}, <i>(a,b,c)</i>
     * should be provided, and this method will in turn return shares of two
     * values, <i>e = this - a</i> and <i>d = other - b</i>.
     *
     * In order to finialize this, the opened values of e and d should be
     * provided along with the used triple to {@link TinyTablesElement#finalizeMultiplication(boolean, boolean, TinyTablesTriple, int)}
     * in order to get the result.
     *
     * @param other
     * @param triple
     * @return
     */
    public Pair<TinyTablesElement, TinyTablesElement> multiply(TinyTablesElement other, TinyTablesTriple triple) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finalize a multiplication started by a call to {@link TinyTablesElement#multiply(boolean)}.
     *
     * @param e
     *            The opened value of the first element returned by
     *            {@link #multiply(TinyTablesElement, TinyTablesTriple)}.
     * @param d
     *            The opened value of the second element returned by
     *            {@link #multiply(TinyTablesElement, TinyTablesTriple)}.
     * @param triple
     *            The triple used in
     *            {@link #multiply(TinyTablesElement, TinyTablesTriple)}.
     * @param playerId
     * @return
     */
    public static TinyTablesElement finalizeMultiplication(boolean e, boolean d, TinyTablesTriple triple, int playerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TinyTablesElement getInstance(boolean share) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
