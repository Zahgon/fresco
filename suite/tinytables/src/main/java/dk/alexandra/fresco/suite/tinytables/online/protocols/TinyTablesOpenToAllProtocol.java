package dk.alexandra.fresco.suite.tinytables.online.protocols;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.network.serializers.BooleanSerializer;
import dk.alexandra.fresco.framework.sce.resources.ResourcePoolImpl;
import dk.alexandra.fresco.framework.value.SBool;
import dk.alexandra.fresco.suite.tinytables.datatypes.TinyTablesElement;
import dk.alexandra.fresco.suite.tinytables.online.TinyTablesProtocolSuite;
import dk.alexandra.fresco.suite.tinytables.online.datatypes.TinyTablesSBool;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * This class represents an open-to-all protocol in the TinyTables preprocessing phase.
 * </p>
 *
 * <p>
 * Here, each of the two players send his share of the masking parameter <i>r</i> to the other
 * player such that each player can add this to the masked input <i>e = b + r</i> to get the
 * unmasked output <i>b</i>.
 * </p>
 *
 * @author Jonas Lindstrøm (jonas.lindstrom@alexandra.dk)
 */
public class TinyTablesOpenToAllProtocol extends TinyTablesProtocol<Boolean> {

    private int id;

    private DRes<SBool> toOpen;

    private Boolean opened;

    public TinyTablesOpenToAllProtocol(int id, DRes<SBool> toOpen) {
        super();
        this.id = id;
        this.toOpen = toOpen;
    }

    @Override
    public EvaluationStatus evaluate(int round, ResourcePoolImpl resourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean out() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
