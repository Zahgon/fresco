package dk.alexandra.fresco.logging;

import dk.alexandra.fresco.framework.network.Network;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class NetworkLoggingDecorator implements Network, PerformanceLogger, Closeable {

    public static final String NETWORK_PARTY_BYTES = "Amount of bytes received pr. party";

    public static final String NETWORK_TOTAL_BYTES = "Total amount of bytes received";

    public static final String NETWORK_TOTAL_BATCHES = "Total amount of batches received";

    private Network delegate;

    private Map<Integer, PartyStats> partyStatsMap;

    public NetworkLoggingDecorator(Network network) {
        this(network, new HashMap<>());
    }

    protected NetworkLoggingDecorator(Network network, Map<Integer, PartyStats> partyStatsMap) {
        this.delegate = network;
        this.partyStatsMap = partyStatsMap;
    }

    @Override
    public byte[] receive(int partyId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNoOfParties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void send(int partyId, byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    class PartyStats {

        private long count;

        private long noBytes;

        public void recordTransmission(int noBytes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public Map<String, Long> getLoggedValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
