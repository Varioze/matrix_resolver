package language;

import language.exception.MRException;
import language.function.MRFunction;
import language.operators.MROperator;
import mth.exception.InvalidMatrixException;

import java.util.Map;

public class MRExpression {

    private String operator;

    private String[] argss;

    public MRExpression(String operator, String... args){
        this.operator = operator;
        this.argss = args;
    }

    public MRExpression(){
    }

    public boolean isNull(){
        return operator == null || argss == null;
    }

    public MRValue evaluate(Map<String,MRValue> cache) throws InvalidMatrixException, MRException {
        MRComputable cmp = MRLibrary.get_op(operator);
        if (cmp == null)
            cmp = MRLibrary.get_fct(operator);


        MRValue[] args = new MRValue[cmp.get_number_of_arguments()];
        MRValueBuilder mrvb = new MRValueBuilder();
        MRReader reader = new MRReader();

        for (int i = 0; i < argss.length; i++) {
            MRValue v = mrvb.get_value(cache,argss[i]);
            if (v == null){
                MRExpression expr = reader.getExpression("= "+argss[i]);//+ '=' because MRReader recognize an expression only if it begins with an equal
                v = expr.evaluate(cache);
            }
            args[i] = v;
        }
            if (cmp instanceof MRFunction f)
                return f.compute(argss);
            else if (cmp != null){ return ((MROperator) cmp).compute(cache,args);}
            else throw new MRException("cannot resolve " + '"' + operator + '"' + " operator");


    }
}
