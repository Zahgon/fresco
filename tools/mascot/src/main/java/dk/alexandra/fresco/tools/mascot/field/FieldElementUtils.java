package dk.alexandra.fresco.tools.mascot.field;

import dk.alexandra.fresco.framework.builder.numeric.Addable;
import dk.alexandra.fresco.framework.builder.numeric.field.FieldDefinition;
import dk.alexandra.fresco.framework.builder.numeric.field.FieldElement;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public final class FieldElementUtils {

    private final FieldDefinition definition;

    private final List<FieldElement> generators;

    /**
     * Creates new {@link FieldElementUtils}.
     *
     * @param definition field definition for underlying field element operations
     */
    public FieldElementUtils(FieldDefinition definition) {
        this.definition = definition;
        this.generators = precomputeGenerators();
    }

    private List<FieldElement> precomputeGenerators() {
        List<FieldElement> generators = new ArrayList<>(definition.getBitLength());
        BigInteger current = BigInteger.ONE;
        for (int i = 0; i < definition.getBitLength(); i++) {
            generators.add(definition.createElement(current));
            current = current.shiftLeft(1);
        }
        return generators;
    }

    /**
     * Multiplies two lists of field elements, pair-wise.
     *
     * @param leftFactors left factors
     * @param rightFactors right factors
     * @return list of products
     */
    public List<FieldElement> pairWiseMultiply(List<FieldElement> leftFactors, List<FieldElement> rightFactors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Multiplies two lists of field elements, pair-wise.
     *
     * @param leftFactors left factors
     * @param rightFactors right factors
     * @return stream of products
     */
    private Stream<FieldElement> pairWiseMultiplyStream(List<FieldElement> leftFactors, List<FieldElement> rightFactors) {
        return IntStream.range(0, leftFactors.size()).mapToObj(idx -> {
            FieldElement l = leftFactors.get(idx);
            FieldElement r = rightFactors.get(idx);
            return l.multiply(r);
        });
    }

    /**
     * Computes inner product of two lists of field elements.
     *
     * @param left left factors
     * @param right right factors
     * @return inner product
     */
    public FieldElement innerProduct(List<FieldElement> left, List<FieldElement> right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Multiplies each value in list by scalar.
     *
     * @param values list of factors
     * @param scalar scalar factor
     * @return list of products
     */
    public List<FieldElement> scalarMultiply(List<FieldElement> values, FieldElement scalar) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes inner product of elements and powers of twos.<br> e0 * 2**0 + e1 * 2**1 + ... + e(n -
     * 1) * 2**(n - 1) Elements must have same modulus, otherwise we get undefined behaviour.
     *
     * @param elements elements to recombine
     * @return recombined elements
     */
    public FieldElement recombine(List<FieldElement> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Duplicates each element stretchBy times. <br> For instance, stretching [e0, e1, e2] by 2
     * results in [e0, e0, e1, e1, e3, e3].
     *
     * @param elements elements to be stretched
     * @param stretchBy number of duplications per element
     * @return stretched list
     */
    public List<FieldElement> stretch(List<FieldElement> elements, int stretchBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Appends padding elements to end of list numPads times.
     *
     * @param elements elements to pad
     * @param padElement element to pad with
     * @param numPads number of times to pad
     * @return padded list
     */
    public List<FieldElement> padWith(List<FieldElement> elements, FieldElement padElement, int numPads) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
