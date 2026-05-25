package dk.alexandra.fresco.lib.bristol;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.binary.ProtocolBuilderBinary;
import dk.alexandra.fresco.framework.value.SBool;
import java.util.ArrayList;
import java.util.List;

public class DefaultBristolCrypto implements BristolCrypto {

    private ProtocolBuilderBinary builder;

    public DefaultBristolCrypto(ProtocolBuilderBinary builder) {
        this.builder = builder;
    }

    @Override
    public DRes<List<SBool>> mult32x32(List<DRes<SBool>> in1, List<DRes<SBool>> in2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<List<SBool>> AES(List<DRes<SBool>> plainText, List<DRes<SBool>> keyMaterial) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<List<SBool>> SHA1(List<DRes<SBool>> input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<List<SBool>> DES(List<DRes<SBool>> plainText, List<DRes<SBool>> keyMaterial) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<List<SBool>> SHA256(List<DRes<SBool>> input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<List<SBool>> MD5(List<DRes<SBool>> input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
