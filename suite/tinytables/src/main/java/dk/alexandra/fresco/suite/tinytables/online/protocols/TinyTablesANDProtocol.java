package dk.alexandra.fresco.suite.tinytables.online.protocols;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.network.serializers.BooleanSerializer;
import dk.alexandra.fresco.framework.sce.resources.ResourcePoolImpl;
import dk.alexandra.fresco.framework.value.SBool;
import dk.alexandra.fresco.suite.tinytables.datatypes.TinyTable;
import dk.alexandra.fresco.suite.tinytables.datatypes.TinyTablesElement;
import dk.alexandra.fresco.suite.tinytables.online.TinyTablesProtocolSuite;
import dk.alexandra.fresco.suite.tinytables.online.datatypes.TinyTablesSBool;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * This class represents an AND protocol in the TinyTables protocol's online phase.
 * </p>
 * <p>
 * Here it is assumed that each of the two players have computed a TinyTable for the protocol such
 * that the <i>(c,d)</i>'th entries from the two tables is an additive secret sharing of <i>(r
 * <sub>u</sub> + c)(r<sub>v</sub> + d) + r<sub>o</sub></i>.
 * <p>
 * Now, both players know the encrypted inputs of the input wires wires <i>e<sub>u</sub> = b
 * <sub>u</sub>+r<sub>u</sub></i> and <i>e<sub>v</sub> = b<sub>v</sub>+r<sub>v</sub></i> where <i>b
 * <sub>u</sub></i> and <i>b<sub>v</sub></i> are the clear text bits, and each now looks up entry
 * <i>(e<sub>u</sub>, e<sub>v</sub>)</i> in his TinyTable and shares this with the other player.
 * Both players now add their share with the other players share to get the masked value of the
 * output wire.
 * </p>
 *
 * @author Jonas Lindstrøm (jonas.lindstrom@alexandra.dk)
 */
public class TinyTablesANDProtocol extends TinyTablesProtocol<SBool> {

    private int id;

    private DRes<SBool> inLeft, inRight;

    private TinyTablesSBool out;

    public TinyTablesANDProtocol(int id, DRes<SBool> inLeft, DRes<SBool> inRight) {
        this.id = id;
        this.inLeft = inLeft;
        this.inRight = inRight;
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
