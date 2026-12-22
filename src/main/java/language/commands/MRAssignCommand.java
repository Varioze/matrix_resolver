package language.commands;

import language.MRValue;
import language.exception.MRException;

import java.util.Map;

public class MRAssignCommand extends MRCommand{
    @Override
    public void execute(Map<String, MRValue> cache, MRValue v, String... var) throws MRException {
        if (cache == null) throw new MRException("Cache cannot be null");
        if (v == null) throw new MRException("Value cannot be null");
        for (String s : var){
            if (!cache.containsKey(s)) throw new MRException("Variable " + s + " is not define.");
            cache.put(s,v);
        }
    }
}
