package language.operators;

import language.MRValue;
import language.exception.MRException;
import language.exception.MRMessage;
import mth.Matrix;
import mth.exception.InvalidMatrixException;

import java.util.Map;

public class MRDotOperator extends MROperator{
    public MRDotOperator() {
        super();
    }

    @Override
    public MRValue compute(Map<String, MRValue> cache, MRValue... args) throws MRException, InvalidMatrixException {
        if (args.length != 2) throw new MRException(MRMessage.INVALID_PARAMETERS);
        MRValue a = args[0];
        MRValue b = args[1];
        if (a == null || b == null) throw new MRException(MRMessage.INVALID_PARAMETERS);

        if (a.v() instanceof Matrix m1 && b.v() instanceof Matrix m2)
            return new MRValue(m1.dot(m2));
        else if (a.v() instanceof Double v1 && b.v() instanceof Double v2)
            return new MRValue(v1 * v2);
        else if (a.v() instanceof Double d && b.v() instanceof Matrix m)
            return new MRValue(m.dot(d));
        else
            throw new MRException(MRMessage.INVALID_OPERATION);
    }

    @Override
    public int get_number_of_arguments() {
        return 2;
    }
}
