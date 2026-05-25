package dk.alexandra.fresco.tools.commitment;

import dk.alexandra.fresco.framework.network.serializers.ByteSerializer;
import java.util.ArrayList;
import java.util.List;

public class HashBasedCommitmentSerializer implements ByteSerializer<HashBasedCommitment> {

    @Override
    public byte[] serialize(HashBasedCommitment comm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] serialize(List<HashBasedCommitment> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HashBasedCommitment deserialize(byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<HashBasedCommitment> deserializeList(byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
