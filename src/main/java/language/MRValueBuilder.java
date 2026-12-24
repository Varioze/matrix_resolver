package language;

import java.util.Map;

public  class MRValueBuilder{
    DoubleBuilder db;
    MatrixBuilder mb;

    public MRValueBuilder(){
        db = new DoubleBuilder();
        mb = new MatrixBuilder();
    }

    public MRValue get_value(Map<String,MRValue> cache, String s){
        MRValue from_cache = cache.get(s);
        if (from_cache != null) return from_cache;

        MRValue d = db.build(s);
        MRValue m = mb.build(s);
        if (d != null) return d;
        return m;
    }
}
