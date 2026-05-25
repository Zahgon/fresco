package dk.alexandra.fresco.framework.util;

/**
 * Contains methods for validating ids.
 */
public final class ValidationUtils {

    private ValidationUtils() {
    }

    /**
     * Validates that the given party id is within the valid range of ids, without a known max id.
     *
     * @param partyId Id to validate
     * @exception IllegalArgumentException if id is not valid
     */
    public static void assertValidId(int partyId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Validates that the given party id is within the valid range of ids, with a known max id.
     *
     * @param partyId Id to validate
     * @param numParties Max id
     * @exception IllegalArgumentException if id is not valid
     */
    public static void assertValidId(int partyId, int numParties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
