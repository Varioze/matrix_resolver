package language.operators;

import language.MRValue;
import language.exception.MRException;
import mth.Matrix;
import mth.exception.InvalidMatrixException;

import java.util.Map;

public class MRVecOperator extends MROperator{
    @Override
    public MRValue compute(Map<String, MRValue> cache, MRValue... args) throws MRException, InvalidMatrixException {
        if (args.length != get_number_of_arguments()) throw new InvalidMatrixException("Invalid number of parameters");
        MRValue matrix = args[0];
        MRValue index = args[1];

        if (matrix.v() instanceof Matrix m && index.v() instanceof Double i){
            return new MRValue(m.get_vec(i.intValue()));
        }

        return null;
    }

    @Override
    public int get_number_of_arguments() {
        return 2;
    }
}
