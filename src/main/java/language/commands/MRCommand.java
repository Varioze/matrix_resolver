package language.commands;

import language.MRValue;
import language.exception.MRException;

import java.util.Map;

public abstract class MRCommand {

    public abstract void execute(Map<String,MRValue> cache, MRValue v, String... var) throws MRException;
}
