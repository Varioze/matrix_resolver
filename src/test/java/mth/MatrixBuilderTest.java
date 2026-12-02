package mth;

import language.MRValue;
import language.MatrixBuilder;
import language.exception.MRException;
import mth.exception.InvalidMatrixException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MatrixBuilderTest {
    /*
  ========DEFAULTS MATRIX========
*/
    double [][] matrix_2x2 = {{1, 2},
                              {3, 4}};

    double [][] matrix_2x3 = {{1, 2, 3},
                              {4, 5, 6}};

    double [][] matrix_3x2_decimals = {{1.27,2.35   },
                                       {3.145,4.89  },
                                       {5.555,6.1257}};

    double [][] matrix_3x3 = {{1, 2, 3},
                              {4, 5, 6},
                              {7, 8, 9}};
    //==============================

    MatrixBuilder mb = new MatrixBuilder();

    @Test
    void test_2x2() throws InvalidMatrixException, MRException {
        String cmd = "[1,2|3,4]";
        Matrix excepted = new Matrix(matrix_2x2);
        Matrix actual;
        MRValue v = mb.build(cmd);
        actual = (Matrix) v.v();
        assertEquals(excepted, actual);
    }

    @Test
    void test_3x3() throws InvalidMatrixException, MRException {
        String cmd = "[1,2,3|4,5,6|7,8,9]";
        Matrix excepted = new Matrix(matrix_3x3);
        Matrix actual;
        MRValue v = mb.build(cmd);
        actual = (Matrix) v.v();
        assertEquals(excepted,actual);
    }

    @Test
    void test_2x3() throws InvalidMatrixException, MRException {
        String cmd = "[1,2,3|4,5,6]";
        Matrix excepted = new Matrix(matrix_2x3);
        Matrix actual;
        MRValue v = mb.build(cmd);
        actual = (Matrix) v.v();
        assertEquals(excepted,actual);

    }

    @Test
    void test_3x2_decimals() throws InvalidMatrixException, MRException {
        String cmd = "[1.27,2.35|3.145,4.89,|5.555,6.1257]";
        Matrix excepted = new Matrix(matrix_3x2_decimals);
        Matrix actual;
        MRValue v = mb.build(cmd);
        actual = (Matrix) v.v();
        assertEquals(excepted,actual);
    }

    @Test
    void test_1x1() throws InvalidMatrixException, MRException {
        String cmd = "[1]";
        double[][] matrix_1x1 = {{1}};
        Matrix excepted = new Matrix(matrix_1x1);
        Matrix actual;
        MRValue v = mb.build(cmd);
        actual = (Matrix) v.v();
        assertEquals(excepted,actual);
    }
}
