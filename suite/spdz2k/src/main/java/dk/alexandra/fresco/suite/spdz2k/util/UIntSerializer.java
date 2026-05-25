package dk.alexandra.fresco.suite.spdz2k.util;

import dk.alexandra.fresco.framework.network.serializers.ByteSerializer;
import dk.alexandra.fresco.suite.spdz2k.datatypes.CompUInt;
import dk.alexandra.fresco.suite.spdz2k.datatypes.CompUIntFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Serializer for {@link CompUInt} instances.
 */
public class UIntSerializer<PlainT extends CompUInt<?, ?, PlainT>> implements ByteSerializer<PlainT> {

    private final CompUIntFactory<PlainT> factory;

    private final int byteLength;

    /**
     * Creates new {@link UIntSerializer}.
     *
     * @param factory factory for creating {@link PlainT} instances.
     */
    public UIntSerializer(CompUIntFactory<PlainT> factory) {
        this.factory = factory;
        this.byteLength = factory.getCompositeBitLength() / 8;
    }

    @Override
    public byte[] serialize(PlainT object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] serialize(List<PlainT> objects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PlainT deserialize(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<PlainT> deserializeList(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
