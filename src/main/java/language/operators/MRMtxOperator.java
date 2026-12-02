package language.operators;

import language.MRValue;
import language.exception.MRException;
import mth.exception.InvalidMatrixException;

import java.util.Map;

public class MRMtxOperator extends MROperator{
    @Override
    public MRValue compute(Map<String, MRValue> cache, String... args) throws MRException, InvalidMatrixException {
        return value_provider.get_value(cache,args[0]);
    }
}
