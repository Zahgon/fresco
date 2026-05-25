package dk.alexandra.fresco.framework.util;

import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class implements the HMac-DRBG (HMac-Deterministic Random Bit Generator) as specified in
 * https://csrc.nist.gov/publications/detail/sp/800-90a/rev-1/final
 *
 * <p>
 * Note that this class is not threadsafe.
 * </p>
 */
public class HmacDrbg implements Drbg {

    private final Logger logger = LoggerFactory.getLogger(HmacDrbg.class);

    private static final String DEFAULT_ALGORITHM = "HmacSHA256";

    private final String algorithm;

    private Mac mac = null;

    // value - internally used
    private byte[] val = null;

    // key material
    private byte[] key = null;

    long reseedCounter;

    private List<byte[]> seeds;

    //2^48
    static final long MAX_RESEED_COUNT = 1L << 48;

    /**
     * Creates an instance of {@link Drbg} which uses the HMac to generate pseudo-random bytes in a
     * streaming fashion using the default algorithm of HmacSHA256.
     *
     * @param seeds The seeds used. If empty, the default 0 seed will be used. NB: This should happen
     *        only during testing as this is highly insecure.
     */
    public HmacDrbg(byte[]... seeds) {
        this(null, seeds);
    }

    /**
     * Creates an instance of {@link Drbg} which uses the HMac to generate pseudo-random bytes in a
     * streaming fashion.
     *
     * @param seeds The seeds to use. Often a single seed will be more than enough as you can perform
     *        the {@link #nextBytes(byte[])} operation 2^48 times before the security guarantee does
     *        not hold and an exception will be thrown. If you expect further calls, add multiple
     *        seeds using this constructor. NB: If no seeds are provided, the highly insecure 0 seed
     *        will be used. This should only be used in a test environment.
     * @param macSupplier The Mac to be used as the HMac hash function. Default is HMacSHA256. If
     *        null, this implementation will use the default value.
     */
    public HmacDrbg(Supplier<Mac> macSupplier, byte[]... seeds) {
        this.seeds = new ArrayList<byte[]>();
        Collections.addAll(this.seeds, seeds);
        if (this.seeds.size() < 1) {
            logger.warn("DRBG initialized with no seeds. Using the very insecure 0 seed. " + "Should only be used during testing");
            this.seeds.add(new byte[] { 0x00 });
        }
        if (macSupplier == null) {
            this.mac = ExceptionConverter.safe(() -> Mac.getInstance(DEFAULT_ALGORITHM), "Missing algorithm");
        } else {
            this.mac = macSupplier.get();
        }
        this.algorithm = this.mac.getAlgorithm();
        this.key = new byte[64];
        this.val = new byte[64];
        for (int i = 0; i < this.val.length; i++) {
            this.val[i] = 1;
        }
        initializeMac(this.key);
        setSeed(this.seeds.remove(0));
    }

    @Override
    public synchronized void nextBytes(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void update(byte[] providedData) {
        this.mac.update(val);
        this.key = this.mac.doFinal(new byte[] { 0x00 });
        initializeMac(this.key);
        this.val = this.mac.doFinal(this.val);
        if (providedData == null) {
            return;
        }
        this.mac.update(this.val);
        this.mac.update(new byte[] { 0x01 });
        this.key = this.mac.doFinal(providedData);
        initializeMac(this.key);
        this.val = mac.doFinal(this.val);
    }

    private void initializeMac(byte[] key) {
        safeInitialize(new SecretKeySpec(key, algorithm));
    }

    void safeInitialize(SecretKey secretKeySpec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void setSeed(byte[] seed) {
        update(seed);
        reseedCounter = 0;
    }
}
