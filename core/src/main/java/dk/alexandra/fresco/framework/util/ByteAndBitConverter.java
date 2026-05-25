package dk.alexandra.fresco.framework.util;

import java.util.BitSet;
import java.util.List;

/**
 * Class for converting.
 */
public class ByteAndBitConverter {

    // This is supposed to be a "static class", ie no instantiation
    private ByteAndBitConverter() {
    }

    /**
     * Converts long to big-endian byte array.
     */
    public static byte[] toByteArray(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts int to big-endian byte array.
     */
    public static byte[] toByteArray(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts an int to its bit representation.
     *
     * @param i an integer
     * @return bit representation of i as {@link BitSet}
     */
    public static BitSet intToBitSet(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert hex string to boolean array. 1 --&gt; true, 0 --&gt; false.
     */
    public static Boolean[] toBoolean(String hex) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert boolean array to hex string. Converts <code>true</code> to <code>1</code> and
     * <code>false</code> to <code>0</code>.
     */
    public static String toHex(boolean[] bits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toHex(List<Boolean> bits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean[] convertArray(Boolean[] in) {
        boolean[] output = new boolean[in.length];
        for (int i = 0; i < in.length; i++) {
            output[i] = in[i].booleanValue();
        }
        return output;
    }
}
