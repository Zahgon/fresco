package dk.alexandra.fresco.suite.tinytables.online.protocols;

import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.network.serializers.BooleanSerializer;
import dk.alexandra.fresco.framework.sce.resources.ResourcePoolImpl;
import dk.alexandra.fresco.framework.value.SBool;
import dk.alexandra.fresco.suite.tinytables.datatypes.TinyTablesElement;
import dk.alexandra.fresco.suite.tinytables.online.TinyTablesProtocolSuite;
import dk.alexandra.fresco.suite.tinytables.online.datatypes.TinyTablesSBool;
import dk.alexandra.fresco.suite.tinytables.prepro.protocols.TinyTablesPreproCloseProtocol;

/**
 * <p>
 * This class represents a close protocol in the online phase of the TinyTables protocol.
 * </p>
 * <p>
 * Here one of the players is the inputter and knows the unmasked input value <i>b</i>. During the
 * preprocessing phase (see {@link TinyTablesPreproCloseProtocol}, the inputter picked a random mask
 * <i>r</i>. Now, he sends the masked value <i>e = b + r</i> to the other player.
 * </p>
 *
 * @author Jonas Lindstrøm (jonas.lindstrom@alexandra.dk)
 */
public class TinyTablesCloseProtocol extends TinyTablesProtocol<SBool> {

    private int id;

    private int inputter;

    private Boolean in;

    private TinyTablesSBool out;

    public TinyTablesCloseProtocol(int id, int inputter, Boolean in) {
        this.id = id;
        this.inputter = inputter;
        this.in = in;
    }

    @Override
    public EvaluationStatus evaluate(int round, ResourcePoolImpl resourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SBool out() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
