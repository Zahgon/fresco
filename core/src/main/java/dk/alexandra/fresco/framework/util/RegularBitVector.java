package dk.alexandra.fresco.framework.util;

import java.util.BitSet;

/**
 * Class for representing a vector of bits. Uses {@link BitSet} to hold the vector.
 * This class allows the construction of bit vector containing an arbitrary amount
 * of elements. Specifically the amount of bits does not need to be divisible by 8.
 */
public class RegularBitVector implements BitVector {

    private final BitSet bits;

    private final int size;

    /**
     * Creates a BitVector from a <code>boolean</code> array.
     *
     * @param array
     *          a <code>boolean</code> array
     */
    public RegularBitVector(boolean[] array) {
        this.bits = BitSetUtils.fromArray(array);
        this.size = array.length;
    }

    /**
     * Creates a BitVector from an array of bytes.
     *
     * @param array an array of bytes
     * @param size the number of bits of <code>array</code> to use for this vector
     */
    public RegularBitVector(byte[] array, int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Size of vector must not be negative but was " + size);
        }
        this.bits = BitSet.valueOf(array);
        this.size = size;
    }

    /**
     * Creates a BitVector with all entries set to zero.
     *
     * @param size size of the vector
     */
    public RegularBitVector(int size) {
        this.size = size;
        this.bits = new BitSet(size);
    }

    @Override
    public int getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean getBit(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBit(int index, boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the bit vector as a byte array, rounding up to the nearest byte if
     * necessary. The representation is little-endian.
     *
     * @return A byte array with the content of this bit vector
     */
    @Override
    public byte[] toByteArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void xor(BitVector other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates new BitVector containing specified range of bits of this BitVector.
     * The bit at position {@code from} (counting from 0) will be included.
     * The bit at position {@code to} (counting from 0) will be excluded.
     *
     * @param from
     *          The position of the first bit to include in the range
     * @param to
     *          The position of the bit AFTER the last bit to include in the range
     * @return A new {@link #RegularBitVector} containing the subset of
     *          [{@code from}, {@code to}[ from this bit vector
     */
    public RegularBitVector getRange(int from, int to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void rangeCheck(int i) {
        if (i < 0 || i >= this.size) {
            throw new IndexOutOfBoundsException("Cannot access index " + i + " on vector of size " + this.size);
        }
    }
}
