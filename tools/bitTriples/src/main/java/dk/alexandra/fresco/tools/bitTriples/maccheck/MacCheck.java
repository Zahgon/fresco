package dk.alexandra.fresco.tools.bitTriples.maccheck;

import dk.alexandra.fresco.framework.MaliciousException;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.util.StrictBitVector;
import dk.alexandra.fresco.tools.bitTriples.BitTripleResourcePool;
import dk.alexandra.fresco.tools.bitTriples.prg.BytePrg;
import dk.alexandra.fresco.tools.bitTriples.utils.VectorOperations;
import java.util.List;

/**
 * Actively-secure protocol for performing a batched MAC check on a set of public bits x. <br> Each
 * party p_i a share of the MAC m_i, and a share of the key d_i. <br> This protocol validates that
 * m_x = (m_1 + ... + m_n) = x * (d_1 + ... + d_n), for every x in the batch.
 */
public class MacCheck {

    private final Network network;

    private final BitTripleResourcePool resourcePool;

    private final BytePrg jointSampler;

    /**
     * Creates a new Mac Check protocol (described in fig. 16).
     *
     * @param resourcePool
     * @param network
     * @param jointSampler
     */
    public MacCheck(BitTripleResourcePool resourcePool, Network network, BytePrg jointSampler) {
        this.resourcePool = resourcePool;
        this.network = network;
        this.jointSampler = jointSampler;
    }

    /**
     * Runs protocol, checking if a set of values and mac shares are valid.
     *
     * @param opened    The public values
     * @param macShares the mac values
     * @param myMac     the mac of the party
     * @return true if mac check was accepted
     */
    public boolean check(StrictBitVector opened, List<StrictBitVector> macShares, StrictBitVector myMac) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
