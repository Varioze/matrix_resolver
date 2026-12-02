package language.operators;

import language.DoubleBuilder;
import language.MRValue;
import language.MatrixBuilder;
import language.exception.MRException;
import mth.exception.InvalidMatrixException;

import java.util.Map;

public abstract class MROperator {

    protected final MRValueBuilder value_provider;

    public MROperator(){
        value_provider = new MRValueBuilder();
    }

    protected class MRValueBuilder{
        DoubleBuilder db;
        MatrixBuilder mb;

        MRValueBuilder(){
            db = new DoubleBuilder();
            mb = new MatrixBuilder();
        }

        MRValue get_value(Map<String,MRValue> cache,String s){
            MRValue from_cache = cache.get(s);
            if (from_cache != null) return from_cache;

            MRValue d = db.build(s);
            MRValue m = mb.build(s);
            if (d != null) return d;
            return m;
        }
    }

    public abstract MRValue compute(Map<String,MRValue> cache, String... args) throws MRException, InvalidMatrixException;
}
