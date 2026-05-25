package dk.alexandra.fresco.tools.ot.otextension;

import dk.alexandra.fresco.framework.MaliciousException;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.util.StrictBitVector;
import java.util.Collections;
import java.util.List;

public class RotSenderImpl extends RotSharedImpl implements RotSender {

    private final CoteSender sender;

    private final OtExtensionResourcePool resources;

    private final Network network;

    /**
     * Construct a sending party for an instance of the random OT extension protocol.
     *
     * @param snd
     *          The correlated OT with error sender this protocol will use
     * @param resources
     *          The common OT extension resources
     * @param network
     *          The network to use
     */
    public RotSenderImpl(CoteSender snd, OtExtensionResourcePool resources, Network network) {
        super(resources.getCoinTossing(), resources.getDigest(), resources.getComputationalSecurityParameter());
        this.sender = snd;
        this.resources = resources;
        this.network = network;
    }

    @Override
    public Pair<List<StrictBitVector>, List<StrictBitVector>> extend(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
