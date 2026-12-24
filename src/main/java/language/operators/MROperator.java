package language.operators;

import language.DoubleBuilder;
import language.MRValue;
import language.MRValueBuilder;
import language.MatrixBuilder;
import language.exception.MRException;
import mth.exception.InvalidMatrixException;

import java.util.Map;

public abstract class MROperator {

    protected final MRValueBuilder value_provider;

    public MROperator(){
        value_provider = new MRValueBuilder();
    }

    public abstract MRValue compute(Map<String,MRValue> cache, MRValue... args) throws MRException, InvalidMatrixException;

    public abstract int get_number_of_arguments();
}
