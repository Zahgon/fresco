package dk.alexandra.fresco.lib.field.integer;

import dk.alexandra.fresco.framework.builder.numeric.field.FieldDefinition;
import dk.alexandra.fresco.framework.util.ValidationUtils;
import java.math.BigInteger;
import java.util.Objects;

/**
 * Holds the most crucial properties about the finite field we are working within.
 */
public class BasicNumericContext {

    // TODO temporary hardcoded statistical security parameter
    private static final int DEFAULT_STATISTICAL_SECURITY = 40;

    private final int statisticalSecurityParam;

    private final int maxBitLength;

    private final int myId;

    private final int noOfParties;

    private final FieldDefinition fieldDefinition;

    private final int defaultFixedPointPrecision;

    /**
     * Construct a new BasicNumericContext.
     *
     * @param maxBitLength The maximum length in bits that the numbers in the application will
     *     have.
     * @param myId my party id
     * @param noOfParties number of parties in computation
     * @param fieldDefinition the field definition used in the application. Nullable.
     * @param defaultFixedPointPrecision the fixed point precision when using the fixed point library
     * @param statisticalSecurityParam the statistical security parameter
     */
    public BasicNumericContext(int maxBitLength, int myId, int noOfParties, FieldDefinition fieldDefinition, int defaultFixedPointPrecision, int statisticalSecurityParam) {
        ValidationUtils.assertValidId(myId, noOfParties);
        this.maxBitLength = maxBitLength;
        this.myId = myId;
        this.noOfParties = noOfParties;
        this.fieldDefinition = fieldDefinition;
        this.defaultFixedPointPrecision = defaultFixedPointPrecision;
        this.statisticalSecurityParam = statisticalSecurityParam;
    }

    /**
     * Construct a new BasicNumericContext.
     *
     * @param maxBitLength The maximum length in bits that the numbers in the application will
     *     have.
     * @param myId my party id
     * @param noOfParties number of parties in computation
     * @param fieldDefinition the field definition used in the application
     * @param defaultFixedPointPrecision the fixed point precision when using the fixed point library
     */
    public BasicNumericContext(int maxBitLength, int myId, int noOfParties, FieldDefinition fieldDefinition, int defaultFixedPointPrecision) {
        this(maxBitLength, myId, noOfParties, fieldDefinition, defaultFixedPointPrecision, DEFAULT_STATISTICAL_SECURITY);
    }

    /**
     * Returns the maximum number of bits a number in the field can contain.
     */
    public int getMaxBitLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the field definition used in the underlying arithmetic protocol suite.
     *
     * @return The field definition used.
     */
    public FieldDefinition getFieldDefinition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the modulus used in the underlying arithmetic protocol suite.
     *
     * @return The modulus used.
     */
    public BigInteger getModulus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the id of the party.
     */
    public int getMyId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the number of players.
     */
    public int getNoOfParties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the fixed point precision used, e.g. the number of bits used to represent the fractional
     * part of a fixed point number.
     */
    public int getDefaultFixedPointPrecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the statistical security parameter.
     */
    public int getStatisticalSecurityParam() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
