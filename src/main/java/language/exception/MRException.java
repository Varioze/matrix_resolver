package language.exception;

public class MRException extends Exception{
    /**
     * Exception threw when user try to perform something
     * impossible in the MR language.
     * @param message String from class MRMessage.
     */
    public MRException(String message) {
        super(message);
    }
}
