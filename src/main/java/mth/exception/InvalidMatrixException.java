package mth.exception;

public class InvalidMatrixException extends Exception {

    /**
     * Exception threw when user try to perform a non-defined operation
     * on a matrix.
     * @param message String from class MatrixMessage.
     */
    public InvalidMatrixException(String message) {
        super(message);
    }
}
