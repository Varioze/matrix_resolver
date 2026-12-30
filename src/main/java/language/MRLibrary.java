package language;

import language.commands.MRAssignCommand;
import language.commands.MRCommand;
import language.commands.MRDefCommand;
import language.operators.*;

import java.util.HashMap;
import java.util.Map;

public class MRLibrary {
    //=======OPERATOR TWO PARAM========
    public static final String PLUS = "plus";
    public static final String SUB = "minus";
    public static final String DOT = "dot";
    public static final String MUL = "mul";
    public static final String POW = "pow";

    //=======OPERATORS ONE PARAM=======
    public static final String DET = "det";
    public static final String DBL = "dbl";
    public static final String MTX = "mtx";
    public static final String TRP = "trp";
    public static final String ID = "id";
    public static final String INV = "inv";
    public static final String COM = "com";

    //============COMMANDS=============
    public static final String DEF = "def";
    public static final String ASSIGN = "asn";

    /**
     * operators map
     */
    private final Map<String, MROperator> opl;

    /**
     * commands map
     */
    private final Map<String, MRCommand> cmdl;

    public MRLibrary(){
        opl = new HashMap<>();
        opl.put(PLUS,new MRPlusOperator());
        opl.put(SUB,new MRMinusOperator());
        opl.put(DOT, new MRDotOperator());
        opl.put(MUL,new MRDotOperator());
        opl.put(DET,new MRDetOperator());
        opl.put(MTX,new MRMtxOperator());
        opl.put(DBL,new MRDblOperator());
        opl.put(TRP,new MRTrpOperator());
        opl.put(POW,new MRPowOperator());
        opl.put(ID,new MRIdmOperator());
        opl.put(INV,new MRInvOperator());
        opl.put(COM,new MRComOperator());


        cmdl = new HashMap<>();
        cmdl.put(DEF,new MRDefCommand());
        cmdl.put(ASSIGN,new MRAssignCommand());
    }

    public boolean is_cmd_valid(String cmd){
        return cmdl.containsKey(cmd);
    }

    public boolean is_op_valid(String op){
        return opl.containsKey(op);
    }

    public MRCommand get_cmd(String cmd){
        return cmdl.get(cmd);
    }

    public MROperator get_op(String op){
        return opl.get(op);
    }
}
