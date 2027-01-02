package language;

import language.commands.MRAssignCommand;
import language.commands.MRCommand;
import language.commands.MRDefCommand;
import language.commands.MRReturnCommand;
import language.exception.MRException;
import language.function.MRFunction;
import language.operators.*;

import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MRLibrary {

    //======OPERATOR THREE PARAM=======
    public static  final String ELEM = "elem";

    //=======OPERATOR TWO PARAM========
    public static final String PLUS = "plus";
    public static final String SUB = "minus";
    public static final String DOT = "dot";
    public static final String MUL = "mul";
    public static final String POW = "pow";
    public static final String VEC = "vec";

    //=======OPERATORS ONE PARAM=======
    public static final String DET = "det";
    public static final String NUM = "num";
    public static final String MTX = "mtx";
    public static final String TRP = "trp";
    public static final String ID = "id";
    public static final String INV = "inv";
    public static final String COM = "com";

    //============COMMANDS=============
    public static final String DEF = "def";
    public static final String ASSIGN = "asn";
    public static final String RETURN = "return";

    //============FUNCTIONS============
    private static final String[] fct =
            {
                    "dft"
            };


    private static MRFunction load(String file_name) throws MRException{
        final String MRL = ".mrl";
        if (file_name.isEmpty()) throw new MRException("file must have a name");

        InputStream stream = MRLibrary.class.getResourceAsStream("/fcts/" + file_name + MRL);
        try (stream){
            if (stream == null) throw new MRException("stream is null");

            String file = new String(stream.readAllBytes(), StandardCharsets.UTF_8);
            MRProgramReader prg_reader = new MRProgramReader();
            return prg_reader.read(file);
        } catch (Exception e){
            throw new MRException(file_name + "cannot be found" + ", ERROR : " + e.getMessage());
        }
    }

    public static MRCommand get_cmd(String cmd){
        return switch(cmd){
            case DEF -> new MRDefCommand();
            case ASSIGN -> new MRAssignCommand();
            case RETURN -> new MRReturnCommand();
            default -> null;
        };
    }

    public static MROperator get_op(String op){
        return switch(op){
            case PLUS -> new MRPlusOperator();
            case SUB -> new MRMinusOperator();
            case POW -> new MRPowOperator();
            case DOT,MUL -> new MRDotOperator();
            case DET -> new MRDetOperator();
            case NUM -> new MRDblOperator();
            case MTX -> new MRMtxOperator();
            case TRP -> new MRTrpOperator();
            case ID -> new MRIdmOperator();
            case VEC -> new MRVecOperator();
            case ELEM -> new MRElemOperator();
            case INV -> new MRInvOperator();
            case COM -> new MRComOperator();
            default ->null;
        };
    }

    public static MRFunction get_fct(String fct) throws MRException{
        return load(fct);
    }
}
