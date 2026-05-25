package dk.alexandra.fresco.lib.common.compare;

import dk.alexandra.fresco.framework.util.ModularReductionAlgorithm;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Misc computation on BigIntegers -- results are cached.
 */
public class MiscBigIntegerGenerators {

    private Map<Integer, BigInteger[]> coefficientsOfPolynomiums;

    private List<BigInteger> twoPowersList;

    private BigInteger modulus;

    private ModularReductionAlgorithm reducer;

    public MiscBigIntegerGenerators(BigInteger modulus) {
        this(modulus, new HashMap<>());
    }

    protected MiscBigIntegerGenerators(BigInteger modulus, HashMap<Integer, BigInteger[]> coefficientsOfPolynomiums) {
        this.coefficientsOfPolynomiums = coefficientsOfPolynomiums;
        this.modulus = modulus;
        twoPowersList = new ArrayList<>(1);
        twoPowersList.add(BigInteger.ONE);
        this.reducer = ModularReductionAlgorithm.getReductionAlgorithm(modulus);
    }

    /**
     * Generate a degree l polynomium P such that P(1) = 1 and P(i) = 0 for i in {2,3,...,l+1}
     *
     * @param l degree of polynomium
     * @return coefficients of P
     */
    public BigInteger[] getPoly(int l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the coefficients of a polynomial of degree <i>l</i> such that
     * <i>f(1) = 1</i> and <i>f(n) = 0</i> for <i>1 &le; n &le; l+1</i> and <i>n
     * &ne; 1</i> in <i>Z<sub>p</sub></i>. The first element in the array is the
     * coefficient of the term with the highest degree, eg. degree <i>l</i>.
     *
     * @param l The desired degree of <i>f</i>
     */
    private BigInteger[] constructPolynomial(int l) {
        /*
     * Let f_i be the polynomial which is the product of the first i of (x-1), (x-2), ..., (x),
     * (x-2), ..., (x-(l+1)). Then f_0 = 1 and f_i = (x-k) f_{i-1} where k = i if i < 1 and k = i+1
     * if i >= 1. Note that we are interested in calculating f(x) = f_l(x) / f_l(1).
     *
     * If we let f_ij denote the j'th coefficient of f_i we have the recurrence relations:
     *
     * f_i0 = 1 for all i (highest degree coefficient)
     *
     * f_ij = f_{i-1, j} - f_{i-1, j-1} * k for j = 1,...,i
     *
     * f_ij = 0 for j > i
     */
        BigInteger[] f = new BigInteger[l + 1];
        // Initial value: f_0 = 1
        f[0] = BigInteger.valueOf(1);
        /*
     * We also calculate f_i(m) in order to be able to normalize f such that f(m) = 1. Note that
     * f_i(m) = f_{i-1}(m)(m - k) with the above notation.
     */
        BigInteger fm = BigInteger.ONE;
        for (int i = 1; i <= l; i++) {
            int k = i;
            k++;
            // Apply recurrence relation
            f[i] = reducer.apply(f[i - 1].multiply(modulus.subtract(BigInteger.valueOf(k))));
            for (int j = i - 1; j > 0; j--) {
                f[j] = reducer.apply(f[j].subtract(BigInteger.valueOf(k).multiply(f[j - 1])));
            }
            fm = reducer.apply(fm.multiply(modulus.subtract(BigInteger.valueOf(k - 1))));
        }
        // Scale all coefficients of f_l by f_l(m)^{-1}.
        fm = fm.modInverse(modulus);
        for (int i = 0; i < f.length; i++) {
            f[i] = reducer.apply(f[i].multiply(fm));
        }
        return f;
    }

    /**
     * Generates a list of [2^0, 2^1, ..., 2^length]
     * @param length
     * @return
     */
    public List<BigInteger> getTwoPowersList(int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generates the sequence: [value, value^2, value^3, ..., value^maxBitSize-1]
     *
     * @param value The base of the exponentiation sequence
     * @param maxBitSize The length of the sequence
     * @return [value, value^2, value^3, ..., value^maxBitSize-1]
     */
    public BigInteger[] getExpFromOInt(BigInteger value, int maxBitSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
