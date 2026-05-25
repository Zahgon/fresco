package dk.alexandra.fresco.tools.mascot.elgen;

import dk.alexandra.fresco.framework.builder.numeric.Addable;
import dk.alexandra.fresco.framework.builder.numeric.field.FieldElement;
import dk.alexandra.fresco.framework.util.SecretSharer;
import dk.alexandra.fresco.tools.mascot.prg.FieldElementPrg;
import java.util.List;
import java.util.Objects;

public class AdditiveSecretSharer implements SecretSharer<FieldElement> {

    private final FieldElementPrg sampler;

    /**
     * Creates new {@link AdditiveSecretSharer}.
     *
     * @param sampler source of randomness
     */
    AdditiveSecretSharer(FieldElementPrg sampler) {
        this.sampler = Objects.requireNonNull(sampler);
    }

    @Override
    public List<FieldElement> share(FieldElement input, int numShares) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldElement recombine(List<FieldElement> shares) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
