package mth;

import mth.exception.InvalidMatrixException;

public interface IMatrix {

    /**
     * multiply a matrix by x
     * @param x number
     * @return Matrix multiplied by x
     */
    public Matrix dot(double x);

    /**
     * multiply a matrix m1 by another matrix m2
     * @param m2 second matrix
     * @return m1 multiplied by m2, null if it is impossible
     */
    public Matrix dot(Matrix m2) throws InvalidMatrixException;

    /**
     * diagonalized a matrix
     * @return a diagonalized version of the matrix
     */
    public Matrix diag();

    /**
     * return an element from the matrix
     * @param col column number
     * @param row row number
     * @return element at matrix[row][col]
     * @throws InvalidMatrixException
     */
    public double get_elem(int row,int col) throws InvalidMatrixException;

    /**
     * Check if two matrix are the same size
     * @param m2 the second matrix
     * @return true if there are the same size, false otherwise
     */
    public boolean are_same_dim(Matrix m2);

    /**
     * Sum of two matrix m1 and m2
     * @param m2 the second matrix
     * @return m1 + m2, return null if it is impossible
     */
    public Matrix plus(Matrix m2) throws InvalidMatrixException;

    /**
     * Substraction of two matrix m1 and m2
     * @param m2 the second matrix
     * @return m1 - m2, return null if it is impossible
     */
    public Matrix sub(Matrix m2) throws InvalidMatrixException;

    /**
     * compute the transposed version of a matrix
     * @return A^T where A is a matrix
     * @throws InvalidMatrixException
     */
    public Matrix transpose() throws InvalidMatrixException;

    /**
     * compute A^n
     * @param n exposant
     * @return A^n where A is a matrix
     */
    public Matrix pow(double n) throws InvalidMatrixException;

    /**
     * compute the trace of a matrix
     * @return the trace
     */
    public double tr() throws InvalidMatrixException;

    /**
     * compute the determinant of a matrix
     * @return the determinant
     */
    public double det() throws InvalidMatrixException;

    /**
     * compute the identity matrix of a matrix
     * @return the identity matrix
     */
    public Matrix id() throws InvalidMatrixException;

    /**
     * compute A^(-1) a matrix A where A.A^(-1) = A.id()
     * @return A^(-1)
     * @throws InvalidMatrixException when A is not square
     */
    public Matrix inv() throws InvalidMatrixException;

    /**
     * compute the cofactor matrix of a matrix
     * @return cofactor matrix
     * @throws InvalidMatrixException when matrix is not square
     */
    public Matrix com() throws InvalidMatrixException;

    /**
     * return the vector according to the index provided by the user
     * @param index index of the vector (first one is 0)
     * @return a Matrix corresponding to the vector
     * @throws InvalidMatrixException
     */
    public Matrix get_vec(int index) throws InvalidMatrixException;
}
