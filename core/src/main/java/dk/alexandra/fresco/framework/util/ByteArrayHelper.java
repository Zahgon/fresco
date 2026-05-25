package dk.alexandra.fresco.framework.util;

import java.util.List;

public class ByteArrayHelper {

    private ByteArrayHelper() {
        // Should not be instantiated
    }

    /**
     * Returns the bit at a given index, reading from left-to-right, from a byte array.
     *
     * @param input an array from which to retrieve a bit
     * @param index the index of the bit
     * @return Returns the bit at the given index, reading from left-to-right
     */
    public static boolean getBit(byte[] input, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets a bit at a given index to a given boolean value.
     *
     * @param input an array in which to set a bit
     * @param index index of the bit to set
     * @param choice value to set the given bit to
     */
    public static void setBit(byte[] input, int index, boolean choice) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes the XOR of each element in a list of byte arrays. This is done in-place in "vector1".
     * If the lists are not of equal length or any of the byte arrays are not of equal size, then an
     * IllegalArgument exception is thrown
     *
     * @param vector1 First input list
     * @param vector2 Second input list
     */
    public static void xor(List<byte[]> vector1, List<byte[]> vector2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes the XOR of each element in a byte array. This is done in-place in "arr1". If the byte
     * arrays are not of equal size, then an IllegalArgument exception is thrown
     *
     * @param arr1 First byte array
     * @param arr2 Second byte array
     */
    public static void xor(byte[] arr1, byte[] arr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shifts a byte array by a given number of positions.
     *
     * @param input the input array
     * @param output an array in which to store the output
     * @param positions number of positions to shift
     */
    public static void shiftArray(byte[] input, byte[] output, int positions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
