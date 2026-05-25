package dk.alexandra.fresco.suite.tinytables.util;

import dk.alexandra.fresco.framework.util.Drng;
import dk.alexandra.fresco.framework.util.StrictBitVector;
import dk.alexandra.fresco.suite.tinytables.datatypes.TinyTablesTriple;
import dk.alexandra.fresco.tools.ot.base.Ot;
import java.util.ArrayList;
import java.util.List;

public class TinyTablesTripleGenerator {

    private final int playerId;

    private final Ot ot;

    private final Drng random;

    /**
     * Creates a new triple generator.
     *
     * @param playerId the id of the player to generate triples for
     * @param random a source of randomness
     * @param ot class for executing OTs
     */
    public TinyTablesTripleGenerator(int playerId, Drng random, Ot ot) {
        this.playerId = playerId;
        this.random = random;
        this.ot = ot;
    }

    /**
     * Generate new multiplication triples (a,b,c). The two players need to call this method at the
     * same time and with the same amount parameter.
     */
    public List<TinyTablesTriple> generate(int amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
