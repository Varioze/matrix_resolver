package language.operators;

import language.MRValue;
import language.exception.MRException;
import language.exception.MRMessage;
import mth.Matrix;
import mth.exception.InvalidMatrixException;

import java.util.Map;

public class MRPowOperator extends MROperator{
    @Override
    public MRValue compute(Map<String, MRValue> cache, String... args) throws MRException, InvalidMatrixException {
        if (args.length != 2) throw new MRException(MRMessage.INVALID_PARAMETERS);
        MRValue a = value_provider.get_value(cache,args[0]);
        MRValue b = value_provider.get_value(cache,args[1]);
        if (a == null) throw new MRException(MRMessage.INVALID_PARAMETERS);
        if (b == null) throw new MRException(MRMessage.INVALID_PARAMETERS);
        if (a.v() instanceof Matrix m && b.v() instanceof Double d)
            return new MRValue(m.pow(d));
        else if (a.v() instanceof Double d1 && b.v() instanceof Double d2)
            return new MRValue(Math.pow(d1,d2));
        else
            throw new MRException(MRMessage.INVALID_OPERATION);
    }
}
