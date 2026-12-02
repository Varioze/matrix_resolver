package language;

import mth.Matrix;

public class MRValue {
    public final static int MATRIX_TYPE = 0;
    public final static int DOUBLE_TYPE = 1;

    private final int value_type;

    private Matrix m;

    private Double d;

    public MRValue(Matrix m){
        this.m = m;
        value_type = MATRIX_TYPE;
    }

    public MRValue(Double d){
        this.d = d;
        value_type = DOUBLE_TYPE;
    }

    /**
     * return value
     * @return a double or a matrix, result need to be cast
     */
    public Object v(){
        return (m == null)? d : m;
    }

    public boolean equals(Object o){
        if (this == o) return true;
        if (o instanceof MRValue v){
            return v().equals(v.v());
        }
        return false;
    }

}
