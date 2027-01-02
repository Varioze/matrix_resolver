package mth;

import mth.exception.InvalidMatrixException;
import mth.exception.MatrixMessage;

import java.util.Objects;

public class Matrix implements IMatrix{

    private double[][] m;

    private final int nb_col;

    private final int nb_row;
    /**
     * Constructor where matrix is already defined,
     * example :
     * double[][] ex = {{1},
     *                  {2}}
     * @param matrix 2D list
     */
    public Matrix(double[][] matrix){
        this.m = matrix;
        this.nb_col = matrix[0].length;
        this.nb_row = matrix.length;
    }

    @Override
    public Matrix dot(double x) {
        double[][] result = new double[nb_row][nb_col];
        for(int row = 0; row < nb_row; row++){
            for (int col = 0; col < nb_col; col++) {
                double em = get_elem_safe(row,col);
                result[row][col] = em * x;
            }
        }
        return new Matrix(result);
    }

    @Override
    public Matrix dot(Matrix m2) throws InvalidMatrixException {
        if (nb_col != m2.nb_row) throw new InvalidMatrixException(MatrixMessage.COL_NOT_EQUALS_TO_ROW);

        double [][] result = new double [nb_row][m2.nb_col];

        for (int C_row = 0; C_row < nb_row; C_row++){
            for (int C_col = 0; C_col < m2.nb_col; C_col++){
                for (int k = 0; k < nb_col; k++) {
                    result [C_row][C_col] += get_elem(C_row,k) * m2.get_elem(k,C_col);
                }
            }
        }


        return new Matrix(result);
    }

    @Override
    public Matrix diag() {
        return null;
    }

    @Override
    public double get_elem(int row, int col) throws InvalidMatrixException{
        try {
            return m[row][col];
        } catch (Exception e){
            throw new InvalidMatrixException("Invalid coordinates");
        }
    }

    @Override
    public boolean are_same_dim(Matrix m2) {
        return m2.nb_row == this.nb_row && m2.nb_col == this.nb_col;
    }

    @Override
    public Matrix plus(Matrix m2) throws InvalidMatrixException {
        if (!are_same_dim(m2)) throw new InvalidMatrixException(MatrixMessage.NOT_SAME_DIMENSION);;

        double[][] result = new double[nb_row][nb_col];

        for (int row = 0; row < nb_row; row++){
            for (int col = 0; col < nb_col; col++){
                double em1 = this.get_elem(row,col);
                double em2 = m2.get_elem(row,col);
                result[row][col] = em1 + em2;
            }
        }
        return new Matrix(result);
    }

    @Override
    public Matrix sub(Matrix m2) throws InvalidMatrixException {
        if (!are_same_dim(m2)) throw new InvalidMatrixException(MatrixMessage.NOT_SAME_DIMENSION);

        double[][] result = new double[nb_row][nb_col];

        for (int row = 0; row < nb_row; row++){
            for (int col = 0; col < nb_col; col++){
                double em1 = this.get_elem(row,col);
                double em2 = m2.get_elem(row,col);
                result[row][col] = em1 - em2;
            }
        }
        return new Matrix(result);
    }

    @Override
    public Matrix transpose() throws InvalidMatrixException{
        double[][] result = new double[nb_col][nb_row];

        for (int col = 0; col < nb_col; col++){
            for (int row = 0; row < nb_row; row++){
                result [col][row] = get_elem(row,col);
            }
        }

        return new Matrix(result);
    }

    @Override
    public Matrix pow(double n) throws InvalidMatrixException {
        if (nb_row != nb_col) throw new InvalidMatrixException(MatrixMessage.NOT_A_SQUARE);
        if (n == 0) return id();

        Matrix result = new Matrix(m);
        for (int i = 1; i < n; i++) {
            result = result.dot(this);
        }
        return result;
    }

    @Override
    public double tr() throws InvalidMatrixException {
        if (nb_row != nb_col) throw new InvalidMatrixException(MatrixMessage.NOT_A_SQUARE);

        double tr = 0;
        for (int i = 0; i < nb_row; i++) {
            tr += get_elem(i,i);
        }
        return tr;
    }

    @Override
    public double det() throws InvalidMatrixException {
        if (nb_row != nb_col) throw new InvalidMatrixException(MatrixMessage.NOT_A_SQUARE);
        if (nb_row == 1) return m [0][0]; //1D
        if (nb_row == 2) return m [0][0] * m [1][1] - m [0][1] * m [1][0]; //2D

        double result = 0;
        int i = 0;
        for (int j = 0; j < nb_col; j++){
            Matrix sub_matrix = remove_row_col(i,j);
            result += Math.pow(-1,i + j) * m[i][j] * sub_matrix.det();
        }

        return result;
    }

    @Override
    public Matrix id() throws InvalidMatrixException {
        if (nb_row != nb_col) throw new InvalidMatrixException(MatrixMessage.NOT_A_SQUARE);

        double [][] res = new double[nb_row][nb_col];

        for (int row = 0; row < nb_row; row++) {
            for (int col = 0; col < nb_col; col++) {
                res [row][col] = (row == col)? 1 : 0;
            }
        }
        return new Matrix(res);
    }

    @Override
    public Matrix inv() throws InvalidMatrixException {
        if (nb_row != nb_col) throw new InvalidMatrixException(MatrixMessage.NOT_A_SQUARE);
        double det = det();
        if (det == 0) throw new InvalidMatrixException(MatrixMessage.DET_IS_ZERO);
        return com().transpose().dot(1/det);
    }

    @Override
    public Matrix com() throws InvalidMatrixException {
        if (nb_row != nb_col) throw new InvalidMatrixException(MatrixMessage.NOT_A_SQUARE);

        double [][] res = new double [nb_row][nb_col];

        for (int i = 0; i < nb_row; i++) {
            for (int j = 0; j < nb_col; j++) {
                Matrix sub_matrix = remove_row_col(i,j);
                res [i][j] = Math.pow(-1,i+j) * sub_matrix.det();
            }
        }
        return new Matrix(res);
    }

    @Override
    public Matrix get_vec(int index) throws InvalidMatrixException {
        if (index >= nb_col) throw new InvalidMatrixException("index is superior to the number of column");
        if (index < 0) throw new InvalidMatrixException("index can't be negative");

        double[][] vec = new double[nb_row][1];
        for (int i = 0; i < nb_row; i++) {
            vec[i][0] = get_elem_safe(i,index);
        }

        return new Matrix(vec);
    }

    @Override
    public boolean equals(Object obj){
        if (obj instanceof Matrix m2) {
            if (! are_same_dim(m2)) return false;

            for (int row = 0; row < nb_row; row++) {
                for (int col = 0; col < nb_col; col++) {
                    if (! Objects.equals(this.get_elem_safe(row, col), m2.get_elem_safe(row, col)))
                        return false;
                }
            }
            return true;
        } else return false;
    }

    @Override
    public String toString(){
        StringBuilder res = new StringBuilder();

        for (int row = 0; row < nb_row; row++){
            for (int col = 0; col < nb_col; col++){
                double d = get_elem_safe(row,col);
                Double test_decimal = d - (int) d;
                String d_string = (test_decimal.equals(0.0))?
                                  ""+ (int) d :
                        Double.toString(d);
                res.append(d_string);
                if (col != nb_col-1)
                    res.append(",");
            }
            if (row != nb_row -1)
                res.append("|");
        }

        return res.toString();
    }

    public Matrix remove_row_col(int row,int col) {
        if (nb_row == 0 || nb_col == 0) return null; //cannot happen theoretically

        int res_row=0,res_col=0;
        double[][] result = new double[nb_row - 1][nb_col - 1];

        for (int i = 0; i < nb_row; i++) {

            if (i != row) {
                for (int j = 0; j < nb_col; j++) {
                    if (j != col) {
                        result[res_row][res_col] = m[i][j];
                        res_col++;
                    }
                }
                res_col=0;
                res_row++;
            }
        }

        return new Matrix(result);
    }

    private Double get_elem_safe(int row,int col){
        return m[row][col];
    }
}
