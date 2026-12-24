package language.operators;

import language.MRValue;
import language.exception.MRException;
import mth.exception.InvalidMatrixException;

import java.util.Map;

public class MRMtxOperator extends MROperator{
    @Override
    public MRValue compute(Map<String, MRValue> cache, MRValue... args) throws MRException, InvalidMatrixException {
        return args[0];
    }

    @Override
    public int get_number_of_arguments() {
        return 1;
    }
}
