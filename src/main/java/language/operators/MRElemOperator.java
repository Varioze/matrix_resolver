package language.operators;

import language.MRValue;
import language.exception.MRException;
import mth.Matrix;
import mth.exception.InvalidMatrixException;

import java.util.Map;

public class MRElemOperator extends MROperator{
    @Override
    public MRValue compute(Map<String, MRValue> cache, MRValue... args) throws MRException, InvalidMatrixException {
        if (args.length != get_number_of_arguments()) throw new MRException("Invalid number of parameters");
        MRValue v1 = args[0];
        MRValue v2 = args[1];
        MRValue v3 = args[2];
        if (v1.v() instanceof Matrix m &&
            v2.v() instanceof Double row &&
            v3.v() instanceof Double col){
            return new MRValue(m.get_elem(row.intValue(),col.intValue()));
        }
        else throw new MRException("Invalid parameters types");
    }

    @Override
    public int get_number_of_arguments() {
        return 3;
    }
}
