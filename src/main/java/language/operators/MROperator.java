package language.operators;

import language.*;
import language.exception.MRException;
import mth.exception.InvalidMatrixException;

import java.util.Map;

public abstract class MROperator extends MRComputable {

    protected final MRValueBuilder value_provider;

    public MROperator(){
        value_provider = new MRValueBuilder();
    }

    public abstract MRValue compute(Map<String,MRValue> cache, MRValue... args) throws MRException, InvalidMatrixException;
}
