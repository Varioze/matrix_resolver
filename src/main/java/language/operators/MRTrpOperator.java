package language.operators;

import language.MRValue;
import language.exception.MRException;
import language.exception.MRMessage;
import mth.Matrix;
import mth.exception.InvalidMatrixException;

import java.util.Map;

public class MRTrpOperator extends MROperator{
    public MRTrpOperator() {
        super();
    }

    @Override
    public MRValue compute(Map<String, MRValue> cache, String... args) throws MRException, InvalidMatrixException {
        if (args.length != 1) throw new MRException(MRMessage.INVALID_PARAMETERS);
        MRValue a = value_provider.get_value(cache,args[0]);
        if (a == null) throw new MRException(MRMessage.INVALID_PARAMETERS);

        if (a.v() instanceof Matrix m)
            return new MRValue(m.transpose());
        else
            throw new MRException(MRMessage.INVALID_OPERATION);
    }
}
