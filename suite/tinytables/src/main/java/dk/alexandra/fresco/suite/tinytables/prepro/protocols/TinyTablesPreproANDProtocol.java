package dk.alexandra.fresco.suite.tinytables.prepro.protocols;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.value.SBool;
import dk.alexandra.fresco.suite.tinytables.datatypes.TinyTable;
import dk.alexandra.fresco.suite.tinytables.datatypes.TinyTablesElement;
import dk.alexandra.fresco.suite.tinytables.prepro.TinyTablesPreproResourcePool;
import dk.alexandra.fresco.suite.tinytables.prepro.datatypes.TinyTablesPreproSBool;

/**
 * This class represents an AND protocol in the preprocessing phase of the TinyTables protocol.
 *
 * <p>Here, each of the two players picks random shares for the mask of the output wire, <i>r
 * <sub>O</sub></i>. Each player also has to calculate a so called <i>TinyTable</i> for this
 * protocol, which are 2x2 matrices such that the <i>(c,d)</i>'th entries from the two tables is an
 * additive secret sharing of <i>(r<sub>u</sub> + c)(r<sub>v</sub> + d) + r<sub>o</sub></i>.
 *
 * <p>
 *
 * @author Jonas Lindstrøm (jonas.lindstrom@alexandra.dk)
 */
public class TinyTablesPreproANDProtocol extends TinyTablesPreproProtocol<SBool> {

    private DRes<SBool> inLeft, inRight;

    private TinyTablesPreproSBool out;

    public TinyTablesPreproANDProtocol(int id, DRes<SBool> inLeft, DRes<SBool> inRight) {
        super();
        this.id = id;
        this.inLeft = inLeft;
        this.inRight = inRight;
    }

    public TinyTablesPreproSBool getInLeft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TinyTablesPreproSBool getInRight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SBool out() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EvaluationStatus evaluate(int round, TinyTablesPreproResourcePool resourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Calculate the TinyTable for this gate.
     *
     * @param playerId The ID of this player.
     * @param product A share of the product of input values for this gate.
     */
    public TinyTable calculateTinyTable(int playerId, TinyTablesElement product) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
