package dk.alexandra.fresco.suite.spdz2k;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.numeric.BuilderFactoryNumeric;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.field.integer.BasicNumericContext;
import dk.alexandra.fresco.suite.spdz2k.datatypes.CompUInt;
import dk.alexandra.fresco.suite.spdz2k.datatypes.CompUIntFactory;
import dk.alexandra.fresco.suite.spdz2k.datatypes.Spdz2kSInt;
import dk.alexandra.fresco.suite.spdz2k.protocols.computations.Spdz2kInputComputation;
import dk.alexandra.fresco.suite.spdz2k.protocols.natives.Spdz2kAddKnownProtocol;
import dk.alexandra.fresco.suite.spdz2k.protocols.natives.Spdz2kKnownSIntProtocol;
import dk.alexandra.fresco.suite.spdz2k.protocols.natives.Spdz2kMultiplyProtocol;
import dk.alexandra.fresco.suite.spdz2k.protocols.natives.Spdz2kOutputSinglePartyProtocol;
import dk.alexandra.fresco.suite.spdz2k.protocols.natives.Spdz2kOutputToAllProtocol;
import dk.alexandra.fresco.suite.spdz2k.protocols.natives.Spdz2kRandomBitProtocol;
import dk.alexandra.fresco.suite.spdz2k.protocols.natives.Spdz2kRandomElementProtocol;
import dk.alexandra.fresco.suite.spdz2k.protocols.natives.Spdz2kSubtractFromKnownProtocol;
import java.math.BigInteger;
import java.util.Objects;

/**
 * Basic native builder for the SPDZ2k protocol suite.
 *
 * @param <PlainT> the type representing open values
 */
public class Spdz2kBuilder<PlainT extends CompUInt<?, ?, PlainT>> implements BuilderFactoryNumeric {

    private final CompUIntFactory<PlainT> factory;

    private final BasicNumericContext numericContext;

    public Spdz2kBuilder(CompUIntFactory<PlainT> factory, BasicNumericContext numericContext) {
        this.factory = factory;
        this.numericContext = numericContext;
    }

    @Override
    public BasicNumericContext getBasicNumericContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Numeric createNumeric(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get result from deferred and downcast result to {@link Spdz2kSInt<PlainT>}.
     */
    private Spdz2kSInt<PlainT> toSpdz2kSInt(DRes<SInt> value) {
        return Objects.requireNonNull((Spdz2kSInt<PlainT>) value.out());
    }
}
