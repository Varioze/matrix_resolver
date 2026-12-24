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
    public MRValue compute(Map<String, MRValue> cache, MRValue... args) throws MRException, InvalidMatrixException {
        if (args.length != 1) throw new MRException(MRMessage.INVALID_PARAMETERS);
        MRValue a = args[0];
        if (a == null) throw new MRException(MRMessage.INVALID_PARAMETERS);

        if (a.v() instanceof Matrix m)
            return new MRValue(m.transpose());
        else
            throw new MRException(MRMessage.INVALID_OPERATION);
    }

    @Override
    public int get_number_of_arguments() {
        return 1;
    }
}
