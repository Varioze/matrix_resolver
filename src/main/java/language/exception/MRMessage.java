package language.exception;

public class MRMessage {

    /**
     * Message that appear when user try to use a function with the incorrect
     * amount of parameters.
     */
    public static final String INVALID_PARAMETERS = "Parameters to this function are invalids";

    /**
     * Message that appear when user try to use a function that don't exist.
     */
    public static final String NOT_AN_OPERATION = "This function doesn't exist";

    /**
     * Message that appear hhen user try to perform an operation on a non-existing variable
     */
    public static final String VARIABLE_DOES_NOT_EXIST = "This variable does not exist";

    /**
     * Message that appear when user try to define an already defined variable
     */
    public static final String VARIABLE_ALREADY_DEFINED = "This variable is already defined";

    /**
     * Message that appear when user try to perform an invalid operation
     */
    public static final String INVALID_OPERATION = "Cannot perform this operation with theses specifics parameters";
}
