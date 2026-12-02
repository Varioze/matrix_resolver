package language.operators;

import language.MRValue;
import language.exception.MRException;
import language.exception.MRMessage;
import mth.Matrix;
import mth.exception.InvalidMatrixException;

import java.util.Map;

public class MRPlusOperator extends MROperator{

    public MRPlusOperator() {
        super();
    }

    @Override
    public MRValue compute(Map<String, MRValue> cache, String... args) throws MRException, InvalidMatrixException {
        if (args.length != 2) throw new MRException(MRMessage.INVALID_PARAMETERS);
        MRValue a = value_provider.get_value(cache,args[0]);
        MRValue b = value_provider.get_value(cache,args[1]);
        if (a == null || b == null) throw new MRException(MRMessage.INVALID_PARAMETERS);

        if (a.v() instanceof Matrix m1 && b.v() instanceof Matrix m2)
            return new MRValue(m1.plus(m2));
        else if (a.v() instanceof Double v1 && b.v() instanceof Double v2)
            return new MRValue(v1 + v2);
        else
            throw new MRException(MRMessage.INVALID_OPERATION);
    }
}
