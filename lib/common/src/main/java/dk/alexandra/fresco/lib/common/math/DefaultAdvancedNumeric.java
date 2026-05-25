package dk.alexandra.fresco.lib.common.math;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.numeric.BuilderFactoryNumeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.collections.sort.KeyedCompareAndSwap;
import dk.alexandra.fresco.lib.common.compare.MiscBigIntegerGenerators;
import dk.alexandra.fresco.lib.common.math.integer.conditional.ConditionalSelect;
import dk.alexandra.fresco.lib.common.math.integer.conditional.SwapIf;
import dk.alexandra.fresco.lib.common.math.integer.binary.IntegerToBitsLogRounds;
import dk.alexandra.fresco.lib.common.math.integer.ProductSIntList;
import dk.alexandra.fresco.lib.common.math.integer.SumSIntList;
import dk.alexandra.fresco.lib.common.math.integer.binary.BitLength;
import dk.alexandra.fresco.lib.common.math.integer.binary.NormalizeSInt;
import dk.alexandra.fresco.lib.common.math.integer.binary.RightShift;
import dk.alexandra.fresco.lib.common.math.integer.binary.Truncate;
import dk.alexandra.fresco.lib.common.math.integer.division.KnownDivisor;
import dk.alexandra.fresco.lib.common.math.integer.division.KnownDivisorRemainder;
import dk.alexandra.fresco.lib.common.math.integer.division.SecretSharedDivisor;
import dk.alexandra.fresco.lib.common.math.integer.exp.Exponentiation;
import dk.alexandra.fresco.lib.common.math.integer.exp.ExponentiationOpenBase;
import dk.alexandra.fresco.lib.common.math.integer.exp.ExponentiationOpenExponent;
import dk.alexandra.fresco.lib.common.math.integer.inv.Inversion;
import dk.alexandra.fresco.lib.common.math.integer.linalg.InnerProduct;
import dk.alexandra.fresco.lib.common.math.integer.linalg.InnerProductOpen;
import dk.alexandra.fresco.lib.common.math.integer.log.Logarithm;
import dk.alexandra.fresco.lib.common.math.integer.mod.Mod2m;
import dk.alexandra.fresco.lib.common.math.integer.sqrt.SquareRoot;
import java.math.BigInteger;
import java.util.List;

/**
 * Default way of producing the protocols within the interface. This default class can be
 * overwritten when implementing {@link BuilderFactoryNumeric} if the protocol suite has a better
 * and more efficient way of constructing the protocols.
 */
public class DefaultAdvancedNumeric implements AdvancedNumeric {

    private final ProtocolBuilderNumeric builder;

    DefaultAdvancedNumeric(ProtocolBuilderNumeric builder) {
        this.builder = builder;
    }

    @Override
    public DRes<SInt> sum(List<DRes<SInt>> inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> product(List<DRes<SInt>> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> div(DRes<SInt> dividend, BigInteger divisor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> div(DRes<SInt> dividend, DRes<SInt> divisor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> mod(DRes<SInt> dividend, BigInteger divisor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> mod2m(DRes<SInt> dividend, int m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<List<DRes<SInt>>> toBits(DRes<SInt> in, int maxInputLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> exp(DRes<SInt> x, DRes<SInt> e, int maxExponentLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> exp(BigInteger x, DRes<SInt> e, int maxExponentLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> exp(DRes<SInt> x, BigInteger e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> sqrt(DRes<SInt> input, int maxInputLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> log(DRes<SInt> input, int maxInputLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> innerProduct(List<DRes<SInt>> vectorA, List<DRes<SInt>> vectorB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> innerProductWithPublicPart(List<BigInteger> vectorA, List<DRes<SInt>> vectorB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<RandomAdditiveMask> additiveMask(int noOfBits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> rightShift(DRes<SInt> input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> rightShift(DRes<SInt> input, int shifts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> truncate(DRes<SInt> input, int shifts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> bitLength(DRes<SInt> input, int maxBitLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> invert(DRes<SInt> x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> condSelect(DRes<SInt> condition, DRes<SInt> left, DRes<SInt> right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<Pair<DRes<SInt>, DRes<SInt>>> swapIf(DRes<SInt> condition, DRes<SInt> left, DRes<SInt> right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<Pair<DRes<SInt>, DRes<SInt>>> normalize(DRes<SInt> input, int targetBitLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<List<Pair<DRes<SInt>, List<DRes<SInt>>>>> keyedCompareAndSwap(Pair<DRes<SInt>, List<DRes<SInt>>> leftKeyAndValue, Pair<DRes<SInt>, List<DRes<SInt>>> rightKeyAndValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SInt> bitsToInteger(List<DRes<SInt>> bits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
