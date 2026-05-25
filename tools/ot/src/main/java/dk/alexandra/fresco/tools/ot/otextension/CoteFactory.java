package dk.alexandra.fresco.tools.ot.otextension;

import dk.alexandra.fresco.framework.network.Network;

/**
 * Container class for a protocol instance of correlated OT extension with errors.
 */
public class CoteFactory {

    private CoteSender sender = null;

    private CoteReceiver receiver = null;

    private final OtExtensionResourcePool resources;

    private final Network network;

    /**
     * Constructs a new correlated OT with errors protocol and constructs the
     * internal sender and receiver objects.
     *
     * @param resources
     *          The common resource pool needed for OT extension
     * @param network
     *          The network instance
     */
    public CoteFactory(OtExtensionResourcePool resources, Network network) {
        this.resources = resources;
        this.network = network;
    }

    /**
     * Returns the sender object for the protocol.
     *
     * @return Returns the sender object for the protocol
     */
    public CoteSender getSender() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the receiver object for the protocol.
     *
     * @return Returns the receiver object for the protocol
     */
    public CoteReceiver getReceiver() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
