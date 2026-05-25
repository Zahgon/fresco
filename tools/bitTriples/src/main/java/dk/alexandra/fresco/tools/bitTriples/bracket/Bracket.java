package dk.alexandra.fresco.tools.bitTriples.bracket;

import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.util.StrictBitVector;
import dk.alexandra.fresco.tools.bitTriples.BitTripleResourcePool;
import dk.alexandra.fresco.tools.bitTriples.cote.CoteInstances;
import dk.alexandra.fresco.tools.bitTriples.maccheck.MacCheck;
import dk.alexandra.fresco.tools.bitTriples.prg.BytePrg;
import dk.alexandra.fresco.tools.bitTriples.utils.VectorOperations;
import dk.alexandra.fresco.tools.ot.otextension.CoteFactory;
import java.util.ArrayList;
import java.util.List;

/**
 * Actively-secure protocol for authenticating secret shared bits (described in fig. 6).
 */
public class Bracket {

    private final Network network;

    private final BitTripleResourcePool resourcePool;

    private final CoteInstances COTeInstances;

    private final BytePrg jointSampler;

    private final StrictBitVector mac;

    /**
     * Create a new []-protocol.
     * @param resourcePool The resource pool
     * @param network The network
     * @param jointSampler a sampler constructed with a joint seed
     */
    public Bracket(BitTripleResourcePool resourcePool, Network network, BytePrg jointSampler) {
        this(resourcePool, network, resourcePool.getLocalSampler().getNext(resourcePool.getComputationalSecurityBitParameter()), jointSampler);
    }

    public Bracket(BitTripleResourcePool resourcePool, Network network, StrictBitVector mac, BytePrg jointSampler) {
        this.resourcePool = resourcePool;
        this.network = network;
        this.jointSampler = jointSampler;
        this.mac = mac;
        COTeInstances = new CoteInstances(resourcePool, network, mac);
    }

    /**
     * Constructs a sharing for a set of random elements.
     * @param amountOfElements the amount of elements
     * @return a list of sharings
     */
    public List<StrictBitVector> input(int amountOfElements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructs a sharing for the given elements.
     * @param input input elements
     * @return a list of sharings
     */
    public List<StrictBitVector> input(StrictBitVector input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Runs n-Share described in Figure 6 and 7. where every party randomly pick a number of shares as
     * input.
     *
     * @param myInput the choice bits as an input vector x^(i)_1,...,x^(i)_k
     * @return
     */
    protected List<StrictBitVector> nShare(StrictBitVector myInput) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * shares input among the parties
     *
     * @param receiver party to input
     * @param receiverInput the input
     * @return list of bitvectors - the sum of the vector is the share of all kappa bits.
     */
    protected List<StrictBitVector> share(int receiver, StrictBitVector receiverInput) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructs the <i>u</i>'s describes in Fig. 7 step 2.
     * @param receiverInput the input of the receiving party
     * @param tResults the <i>t</i>'s resulting from extending COTe
     * @return the list of <i>u</i>'s
     */
    protected List<StrictBitVector> constructUs(StrictBitVector receiverInput, List<List<StrictBitVector>> tResults) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the COTe instances used in this protocol
     * @return COTe instances
     */
    public CoteInstances getCOTeInstances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
