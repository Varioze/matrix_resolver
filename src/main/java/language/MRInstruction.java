package language;

import language.commands.MRCommand;
import language.exception.MRException;
import language.operators.MROperator;
import mth.exception.InvalidMatrixException;

import java.util.Map;

public class MRInstruction {
    private final MRCommand cmd;
    private final MRExpression expr;
    private final String[] vars;

    public MRInstruction(MRCommand cmd, MRExpression expr, String... vars){
        this.cmd = cmd;
        this.expr = expr;
        this.vars = vars;
    }

    public void execute(Map<String,MRValue> cache) throws MRException, InvalidMatrixException {
        if (!expr.isNull())
            cmd.execute(cache, expr.evaluate(cache), vars);
        else
            cmd.execute(cache,null,vars);
    }
}
