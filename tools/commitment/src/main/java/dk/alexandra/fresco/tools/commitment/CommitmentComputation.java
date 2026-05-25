package dk.alexandra.fresco.tools.commitment;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.network.serializers.ByteSerializer;
import dk.alexandra.fresco.framework.util.Drbg;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.lib.generic.BroadcastComputation;
import dk.alexandra.fresco.lib.generic.InsecureBroadcastProtocol;
import java.util.ArrayList;
import java.util.List;

/**
 * Protocol for all parties to commit to a value each and open it to the other parties.
 */
public class CommitmentComputation implements Computation<List<byte[]>, ProtocolBuilderNumeric> {

    private final ByteSerializer<HashBasedCommitment> commitmentSerializer;

    private final byte[] value;

    private final Drbg localDrbg;

    public CommitmentComputation(ByteSerializer<HashBasedCommitment> commitmentSerializer, byte[] value, Drbg localDrbg) {
        this.commitmentSerializer = commitmentSerializer;
        this.value = value;
        this.localDrbg = localDrbg;
    }

    @Override
    public DRes<List<byte[]>> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<byte[]> open(List<HashBasedCommitment> commitments, List<byte[]> openings, int noOfParties) {
        List<byte[]> result = new ArrayList<>(commitments.size());
        for (int i = 0; i < noOfParties; i++) {
            HashBasedCommitment commitment = commitments.get(i);
            byte[] opening = openings.get(i);
            result.add(commitment.open(i + 1, opening));
        }
        return result;
    }
}
