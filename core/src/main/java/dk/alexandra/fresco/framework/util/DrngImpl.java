package dk.alexandra.fresco.framework.util;

import java.math.BigInteger;
import java.util.Objects;

/**
 * A simple implementation based on a deterministic bit generator.
 */
public class DrngImpl implements Drng {

    private static final int RANDOMBUFFER_SIZE = 16;

    private Drbg drbg;

    private byte[] randomBytes = new byte[RANDOMBUFFER_SIZE];

    private int bitsLeft = 0;

    /**
     * Creates a number generator from a bit generator.
     * @param drbg a deterministic random bit generator. Not nullable.
     */
    public DrngImpl(Drbg drbg) {
        this.drbg = Objects.requireNonNull(drbg);
    }

    @Override
    public int nextInt(int limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long nextLong(long limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigInteger nextBigInteger(BigInteger limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextBit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private byte[] getBytes(int bitSize) {
        int residue = bitSize % 8;
        residue = (residue == 0) ? 8 : residue;
        int byteSize = bitSize / 8 + (1 - (residue / 8));
        byte[] bytes = new byte[byteSize];
        drbg.nextBytes(bytes);
        bytes[0] &= ~(0b11111111 << residue);
        return bytes;
    }
}
