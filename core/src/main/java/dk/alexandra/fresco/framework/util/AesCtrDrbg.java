package dk.alexandra.fresco.framework.util;

import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * Implementation of a deterministic random bit generator (DRBG) using AES in counter mode.
 */
public class AesCtrDrbg implements Drbg {

    /**
     * The byte length required of the seed to an AesCtrDrbg.
     */
    public static final int SEED_LENGTH = 32;

    private static final int IV_LENGTH = 16;

    private static final int KEY_LENGTH = 16;

    private static final long RESEED_LIMIT = 1L << 48;

    private static final int UPDATE_LIMIT = 1 << 16;

    private Cipher cipher;

    private int generatedBytes;

    private int reseedCounter;

    /**
     * Creates a new DRBG based on AES in counter mode with securely-generated random seed.
     */
    public AesCtrDrbg() {
        this(generateSeed());
    }

    /**
     * Creates a new DRBG based on AES in counter mode.
     *
     * @param seed the seed for the DRBG. This must be a must be {@value #SEED_LENGTH} bytes long and
     *        should be uniformly random.
     * @throws IllegalArgumentException if seed is not of the correct length ({@value #SEED_LENGTH}
     *         bytes)
     */
    public AesCtrDrbg(byte[] seed) {
        if (seed.length != SEED_LENGTH) {
            throw new IllegalArgumentException("Seed must be exactly " + SEED_LENGTH + " bytes, but the given seed is " + seed.length + " bytes long");
        }
        byte[] key = new byte[KEY_LENGTH];
        byte[] iv = new byte[IV_LENGTH];
        System.arraycopy(seed, 0, key, 0, KEY_LENGTH);
        System.arraycopy(seed, KEY_LENGTH, iv, 0, IV_LENGTH);
        this.cipher = ExceptionConverter.safe(() -> Cipher.getInstance("AES/CTR/NoPadding"), "General exception in creating the cipher");
        initCipher(key, iv);
        reseedCounter = 0;
        generatedBytes = 0;
    }

    @Override
    public void nextBytes(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generates enough pseudo-random bytes to fill a given array.
     * <p>
     * Note: this method is unsafe the sense that it expects two array of equal size at most
     * {@value #UPDATE_LIMIT} and does not check for this.
     * </p>
     *
     * @param zeroes an array of zero bytes of length equal to output array.
     * @param output an array of size at most {@value #UPDATE_LIMIT} which will be filled with pseudo
     *        random bytes.
     */
    void nextBytesBounded(byte[] zeroes, byte[] output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Initializes an AES cipher with a given key and iv.
     *
     * @param key the key
     * @param iv the iv
     */
    void initCipher(byte[] key, byte[] iv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Increment the reseed counter of this DRBG.
     */
    void incrementReseedCounter(long increment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void update() {
        incrementReseedCounter(1);
        generatedBytes = 0;
        byte[] key = new byte[KEY_LENGTH];
        byte[] iv = new byte[IV_LENGTH];
        nextBytes(iv);
        nextBytes(key);
        initCipher(key, iv);
    }

    private static byte[] generateSeed() {
        byte[] randomSeed = new byte[SEED_LENGTH];
        new SecureRandom().nextBytes(randomSeed);
        return randomSeed;
    }
}
