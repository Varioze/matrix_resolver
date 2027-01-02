package language;

import language.commands.MRCommand;
import language.exception.MRException;
import language.operators.MROperator;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MRExecution {

    private final Map<String, MRValue> cache;

    public static final String OK = "OK -> Execution de ";
    public static final String FAILED = "FAILED -> ";

    public MRExecution(){
        cache = new HashMap<>();
    }

    public String execute(String line){
        try {
            MRReader rdr = new MRReader();
            MRCommand cmd = rdr.getCommand(line);
            String[] vars = rdr.getVariables(line);
            MRExpression expr = rdr.getExpression(line);
            MRInstruction instr = new MRInstruction(cmd,expr,vars);
            instr.execute(cache);
            return OK + '"' + line + '"';
        } catch (Exception e){
            return FAILED + e.getMessage();
        }
    }


    public boolean is_defined(String key){
        return cache.containsKey(key);
    }

    public MRValue get_from_cache(String key){
        return cache.get(key);
    }

    public Map<String,MRValue> get_cache(){return cache;}
}
