package language.commands;

import language.MRValue;
import language.MRValueBuilder;
import language.exception.MRException;

import java.util.Map;

public class MRReturnCommand extends MRCommand{
    @Override
    public void execute(Map<String, MRValue> cache, MRValue v, String... var) throws MRException {
        final String RETURN = "RETURN";

        MRValueBuilder mrvb = new MRValueBuilder();
        MRValue to_return = mrvb.get_value(cache,var[0]);
        if (to_return != null) cache.put(RETURN,to_return);
    }
}
