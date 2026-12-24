package language;

import language.exception.MRException;
import language.operators.MROperator;
import mth.exception.InvalidMatrixException;

import java.util.Map;

public class MRExpression {

    private String operator;

    private String[] argss;

    private MRLibrary lib;

    public MRExpression(String operator, String... args){
        this.operator = operator;
        this.argss = args;
        this.lib = new MRLibrary();
    }

    public MRExpression(){
        this.lib = new MRLibrary();
    }

    public boolean isNull(){
        return operator == null || argss == null;
    }

    public MRValue evaluate(Map<String,MRValue> cache) throws InvalidMatrixException, MRException {
        MROperator op = lib.get_op(operator);
        MRValue[] args = new MRValue[op.get_number_of_arguments()];
        MRValueBuilder mrvb = new MRValueBuilder();
        MRReader reader = new MRReader();

        for (int i = 0; i < argss.length; i++) {
            MRValue v = mrvb.get_value(cache,argss[i]);
            if (v == null){
                MRExpression expr = reader.getExpression("= "+argss[i]);//+ '=' because MRReader recognize an expression only if it begin with an equal
                System.out.println("="+argss[i]);
                v = expr.evaluate(cache);
            }
            args[i] = v;
        }
        return op.compute(cache,args);

    }
}
