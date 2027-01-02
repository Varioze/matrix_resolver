package language.function;

import language.MRComputable;
import language.MRExecution;
import language.MRInstruction;
import language.MRValue;
import language.commands.MRCommand;
import language.exception.MRException;
import mth.exception.InvalidMatrixException;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class MRFunction extends MRComputable {
    private MRExecution inner_exec;
    private ArrayList<MRInstruction> instr_list;
    private static final String RETURN = "RETURN";


    //FUNC INFO
    private String name;
    private int nb_params;

    public MRFunction(String name, int nb_param, ArrayList<MRInstruction> instrs){
        this.name = name;
        this.nb_params = nb_param;
        this.inner_exec = new MRExecution();
        this.instr_list = instrs;
    }

    public MRValue compute(String... params) throws MRException, InvalidMatrixException{
        if (params.length != nb_params) throw new MRException("too many parameters in " + name + " function");

        /*
        MRL PROGRAMS EXAMPLES :

        //NAME:dot2
        //PARAM:1
        def res;
        asn res = dot (num 2) PARAM0;
        return res;
         */

        final String PARAM = "PARAM";
        final String DEF = "def ";
        final String ASN = "asn ";
        for (int i = 0; i < params.length; i++) {
            inner_exec.execute(DEF + PARAM + i);
            inner_exec.execute(ASN + PARAM + i + " = " + params[i]);
        }

        for (MRInstruction instr : instr_list){
            instr.execute(inner_exec.get_cache());
        }
        MRValue res = inner_exec.get_from_cache(RETURN);
        if (res == null) throw new MRException("return missing in " + name + " function");

        inner_exec = new MRExecution();
        return res;
    };

    public String get_name(){
        return this.name;
    }

    @Override
    public int get_number_of_arguments() {
        return nb_params;
    }
}
