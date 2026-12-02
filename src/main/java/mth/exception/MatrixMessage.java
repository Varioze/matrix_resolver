package mth.exception;

public final class MatrixMessage {

    private MatrixMessage(){}

    /**
     * message that appear when user try to perform an operation meant
     * for a square matrix on a rectangle matrix (like m.id()).
     */
    public static final String NOT_A_SQUARE = "matrix need to be square to compute this operation (dimension m.m).";

    /**
     * message that appear when user try to perform an operation meant
     * for two matrix where dim(m1) == dim(m2) but dim(m1) != dim(m2) (like m1.plus(m2)).
     */
    public static final String NOT_SAME_DIMENSION = "matrix m2 need to be at the same dimension as matrix m1 (dim(m1) == dim(m2).)";

    /**
     * message that appear when user try to perform an operation meant
     * for two matrix where dim(m1) == m*n and dim(m2) == n*m
     */
    public static final String COL_NOT_EQUALS_TO_ROW = "matrix m2 need to have the same amount of rows as the amount of columns from m1 (dim(m1) = m*n, dim(m2) = n*k";

    /**
     * message that appear when user try to perform an operation meant
     * for a matrix where det(m) != 0
     */
    public static final String DET_IS_ZERO = "the determinant of the matrix is equal to zero but to perform this action we need m.det() different from zero. ";
}
