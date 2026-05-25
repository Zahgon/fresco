package dk.alexandra.fresco.suite.tinytables.prepro.protocols;

import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.value.SBool;
import dk.alexandra.fresco.suite.tinytables.datatypes.TinyTablesElement;
import dk.alexandra.fresco.suite.tinytables.prepro.TinyTablesPreproResourcePool;
import dk.alexandra.fresco.suite.tinytables.prepro.datatypes.TinyTablesPreproSBool;

/**
 * <p>
 * This class represents a close protocol in the preprocessing phase of the TinyTables protocol.
 * </p>
 *
 * <p>
 * Here the one player, the inputter, knows the input value <i>b</i>, and he picks a random mask
 * <i>r</i> and sends <i>e = b + r</i> to the other player, who simply assigns <code>false</code>
 * to
 * his share of the mask.
 * </p>
 *
 * @author Jonas Lindstrøm (jonas.lindstrom@alexandra.dk)
 */
public class TinyTablesPreproCloseProtocol extends TinyTablesPreproProtocol<SBool> {

    private int inputter;

    private TinyTablesPreproSBool out;

    public TinyTablesPreproCloseProtocol(int id, int inputter) {
        this.id = id;
        this.inputter = inputter;
    }

    @Override
    public EvaluationStatus evaluate(int round, TinyTablesPreproResourcePool resourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SBool out() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
