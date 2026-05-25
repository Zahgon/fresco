package dk.alexandra.fresco.framework.configuration;

import dk.alexandra.fresco.framework.Party;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.util.ValidationUtils;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class NetworkConfigurationImpl implements NetworkConfiguration {

    private final int myId;

    private final Map<Integer, Party> parties;

    public NetworkConfigurationImpl(int myId, Map<Integer, Party> parties) {
        // Validation
        Objects.requireNonNull(parties);
        checkAddressesUnique(parties);
        ValidationUtils.assertValidId(myId);
        if (parties.get(myId) == null) {
            throw new RuntimeException(String.format("myId %d must be in the parties map: %s", myId, parties));
        }
        // Set fields
        this.myId = myId;
        this.parties = parties;
    }

    @Override
    public Party getParty(int id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMyId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Party getMe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int noOfParties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verifies that all party addresses are unique.
     */
    private static void checkAddressesUnique(Map<Integer, Party> parties) {
        Set<Pair<String, String>> addresses = new HashSet<>();
        for (Party party : parties.values()) {
            addresses.add(new Pair<>(party.getHostname(), Integer.toString(party.getPort())));
        }
        if (addresses.size() != parties.size()) {
            throw new IllegalArgumentException("Party addresses must be unique: " + parties);
        }
    }
}
