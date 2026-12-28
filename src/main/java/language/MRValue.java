package language;

import mth.Matrix;

import java.awt.*;

public class MRValue {

    private Matrix m;

    private Double d;

    public MRValue(Matrix m){
        this.m = m;
    }

    public MRValue(Double d){
        this.d = d;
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

    public String toString(){
        Object v = v();
        if (v instanceof Matrix matrix)
            return matrix.toString();
        if (v instanceof Double d){
            Double test_decimal = d - d.intValue();
            return (test_decimal.equals(0.00000000000))?
                    ""+ d.intValue() :
                    d.toString();
        }
        return "";
    }


}
