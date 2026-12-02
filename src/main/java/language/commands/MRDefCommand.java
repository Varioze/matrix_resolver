package language.commands;

import language.MRValue;
import language.exception.MRException;

import java.util.Map;

public class MRDefCommand extends MRCommand{
    @Override
    public void execute(Map<String, MRValue> cache, MRValue v, String... var) throws MRException {
        if (cache == null) throw new MRException("Cache cannot be null");
        for (String s : var){
            cache.put(s,null);
        }
    }
}
