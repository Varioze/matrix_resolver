package mth;

import mth.exception.InvalidMatrixException;
import mth.exception.MatrixMessage;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class MatrixTest {
    /*
      ========DEFAULTS MATRIX========
    */
    double [][] matrix_2x2 = {{1, 2},
                              {3, 4}};

    double [][] matrix_2x3 = {{1, 2, 3},
                              {4, 5, 6}};

    double [][] matrix_3x2 = {{1,2},
                              {3,4},
                              {5,6}};

    double [][] matrix_3x3 = {{1, 2, 3},
                              {4, 5, 6},
                              {7, 8, 9}};
    //==============================

    @Test
    void test_addition_1(){
        Matrix m1 = new Matrix(matrix_2x2);
        try {
            Matrix plus = m1.plus(m1);
            double[][] excepted_result = {{2, 4},
                                          {6, 8}};
            Matrix excepted = new Matrix(excepted_result);
            assertEquals(excepted, plus);
        } catch (InvalidMatrixException e){
            e.printStackTrace();
        }
    }

    @Test
    void test_addition_2(){
        Matrix m1 = new Matrix(matrix_2x2);
        Matrix m2 = new Matrix(matrix_2x3);
        InvalidMatrixException e = assertThrows(InvalidMatrixException.class,() -> m1.plus(m2));
        String msg = e.getMessage();
        assertEquals(MatrixMessage.NOT_SAME_DIMENSION,msg);
    }

    @Test
    void test_sub_1(){
        Matrix m1 = new Matrix(matrix_2x2);
        try {
            Matrix sub = m1.sub(m1);
            double[][] excepted_result = {{0, 0},
                    {0, 0}};
            Matrix excepted = new Matrix(excepted_result);
            assertEquals(excepted, sub);
        } catch (InvalidMatrixException e){
            e.printStackTrace();
        }
    }

    @Test
    void test_sub_2(){
        Matrix m1 = new Matrix(matrix_2x2);
        Matrix m2 = new Matrix(matrix_3x3);
        InvalidMatrixException e = assertThrows(InvalidMatrixException.class,() -> m1.sub(m2));
        String msg = e.getMessage();
        assertEquals(MatrixMessage.NOT_SAME_DIMENSION,msg);
    }

    @Test
    void test_dot_1(){
        Matrix m1 = new Matrix(matrix_2x2);
        Matrix dot = m1.dot(2);
        double [][] excepted_result = {{2,4},
                                       {6,8}};
        Matrix excepted = new Matrix(excepted_result);
        assertEquals(dot, excepted);
    }

    @Test
    void test_dot_2(){
        Matrix m1 = new Matrix(matrix_2x2);
        try {
            Matrix dot = m1.dot(m1);
            double [][] excepted_result = {{7,10},
                                           {15,22}};
            Matrix excepted = new Matrix(excepted_result);
            assertEquals(excepted, dot);
        } catch (InvalidMatrixException e){
            e.printStackTrace();
        }
    }

    @Test
    void test_dot_3(){
        Matrix m1 = new Matrix(matrix_2x3);
        Matrix m2 = new Matrix(matrix_3x2);
        try {
            Matrix dot = m1.dot(m2);
            double [][] excepted_result = {{22, 28},
                                           {49, 64}};
            Matrix excepted = new Matrix(excepted_result);
            assertEquals(excepted, dot);
        } catch (InvalidMatrixException e){
            e.printStackTrace();
        }
    }

    @Test
    void test_dot_4(){
        Matrix m1 = new Matrix(matrix_2x2);
        Matrix m2 = new Matrix(matrix_3x2);
        InvalidMatrixException e = assertThrows(InvalidMatrixException.class,() -> m1.dot(m2));
        String msg = e.getMessage();
        assertEquals(MatrixMessage.COL_NOT_EQUALS_TO_ROW,msg);
    }

    @Test
    void test_transpose_1() throws InvalidMatrixException{
        Matrix m = new Matrix(matrix_2x3);
        Matrix mt = m.transpose();
        double [][] excepted_result = {{1, 4},
                                       {2, 5},
                                       {3, 6}};
        Matrix excepted = new Matrix(excepted_result);
        assertEquals(mt, excepted);
    }

    @Test
    void test_transpose_2() throws InvalidMatrixException{
        Matrix m = new Matrix(matrix_2x3);
        Matrix mt = m.transpose();
        Matrix mtt = mt.transpose();
        assertEquals(m, mtt);
    }

    @Test
    void test_tr_1(){
        Matrix m = new Matrix(matrix_2x2);
        try {
            double tr = m.tr();
            assertEquals(5, tr);
        } catch (InvalidMatrixException e){
            e.printStackTrace();
        }
    }

    @Test
    void test_tr_2(){
        Matrix m = new Matrix(matrix_3x2);
        InvalidMatrixException e = assertThrows(InvalidMatrixException.class, m::tr);
        String msg = e.getMessage();
        assertEquals(MatrixMessage.NOT_A_SQUARE,msg);
    }

    @Test
    void test_remove_row_col(){
        Matrix m = new Matrix(matrix_3x3);
        Matrix actual1 = m.remove_row_col(0,0);
        Matrix actual2 = m.remove_row_col(1,1);


        double [][] excepted_result_1 = {{5,6},
                                        {8,9}};
        Matrix result1 = new Matrix(excepted_result_1);

        double [][] excepted_result_2 = {{1,3},
                                         {7,9}};
        Matrix result2 = new Matrix(excepted_result_2);
        assertEquals(result1, actual1);
        assertEquals(result2, actual2);
    }

    @Test
    void test_det_1(){
        Matrix m = new Matrix(matrix_3x3);
        try {
            double det = m.det();

            assertEquals(0, det);
        } catch (InvalidMatrixException e){
            e.printStackTrace();
        }
    }

    @Test
    void test_det_2(){
        double [][] matrix_3x3_bis = {{1,2,3},
                                      {4,0,6},
                                      {7,8,9}};
        Matrix m = new Matrix(matrix_3x3_bis);
        try {
            double det = m.det();

            assertEquals(60, det);
        } catch (InvalidMatrixException e){
            e.printStackTrace();
        }
    }

    @Test
    void test_det_3(){
        Matrix m = new Matrix(matrix_2x3);
        InvalidMatrixException e = assertThrows(InvalidMatrixException.class, m::det);
        String msg = e.getMessage();
        assertEquals(MatrixMessage.NOT_A_SQUARE,msg);
    }

    @Test
    void test_det_4(){
        double [][] vals = {{7,4,8,3},{6,3,2,9},{-2,3,-5,6},{-9,-7,8,-4}};
        Matrix m = new Matrix(vals);
        try{
            double det = m.det();
            assertEquals(3970,det);
        } catch (InvalidMatrixException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void test_id_1(){
        Matrix m = new Matrix(matrix_3x3);
        double [][] excepted_result = {{1, 0, 0},
                                       {0, 1, 0},
                                       {0, 0, 1}};
        try {
            Matrix id = m.id();
            Matrix excepted = new Matrix(excepted_result);
            assertEquals(excepted,id);
        }catch (InvalidMatrixException e){
            e.printStackTrace();
        }
    }

    @Test
    void test_id_2(){
        Matrix m = new Matrix(matrix_2x3);
        InvalidMatrixException e = assertThrows(InvalidMatrixException.class, m::id);
        assertEquals(MatrixMessage.NOT_A_SQUARE,e.getMessage());
    }

    @Test
    void test_pow_1(){
        Matrix m = new Matrix(matrix_3x3);
        double [][] excepted_result = {{468, 576, 684},
                                       {1062, 1305, 1548},
                                       {1656, 2034, 2412}};
        try {
            Matrix pow3 = m.pow(3);
            Matrix excepted = new Matrix(excepted_result);
            assertEquals(excepted,pow3);
        } catch (InvalidMatrixException e){e.printStackTrace();}
    }

    @Test
    void test_pow_2(){
        Matrix m = new Matrix(matrix_3x3);
        try {
            Matrix pow0 = m.pow(0);
            Matrix excepted = m.id() ;
            assertEquals(excepted,pow0);
        } catch (InvalidMatrixException e){e.printStackTrace();}
    }

    @Test
    void test_inv_1(){
        double [][] det_not_0_2x2 = {{2, 1},
                                     {1, 1}};
        double [][] excepted_result = {{1, -1},
                                       {-1, 2}};
        Matrix excepted = new Matrix(excepted_result);
        Matrix m = new Matrix(det_not_0_2x2);
        try{
            Matrix inv = m.inv();
            assertEquals(excepted,inv);

            Matrix test_inv_base = inv.dot(m);
            assertEquals(m.id(),test_inv_base);
        } catch (InvalidMatrixException e){e.printStackTrace();}
    }
}