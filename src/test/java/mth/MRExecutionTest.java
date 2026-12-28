package mth;

import language.MRExecution;
import language.MRValue;
import mth.exception.InvalidMatrixException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MRExecutionTest {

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

    MRExecution exec;

    String def_1 = "def A";
    String def_2 = "def A,d1,d2";
    String asn_1 = "asn A= mtx [1,2|3,4]";
    String asn_2 = "asn d1= dbl 5";
    String asn_3 = "asn d2= dbl 1";
    String asn_4 = "asn d1= sub d1 d2";
    String asn_5 = "asn A= dot d1 A";

    //===WITH PARENTHESES===
    String asnp_1 = "asn d1 = pls (pls (dbl 1) (dbl 1)) (dbl 1)";
    String asnp_2 = "asn A = idm (dot (dbl 3) (mtx [1,2|3,4]))";
    String asnp_3 = "asn A = dot (det A) A";

    @Test
    void defined_1(){
        exec = new MRExecution();
        exec.execute(def_1);
        boolean is_defined = exec.is_defined("A");
        assertTrue(is_defined);
    }

    @Test
    void defined_2(){
        exec = new MRExecution();
        exec.execute(def_2);
        boolean is_defined = exec.is_defined("A") && exec.is_defined("d1") && exec.is_defined("d2");
        assertTrue(is_defined);
    }

    @Test
    void asn_1(){
        exec = new MRExecution();
        exec.execute(def_1);
        exec.execute(asn_1);
        MRValue actual = exec.get_from_cache("A");
        MRValue excepted = new MRValue(new Matrix(matrix_2x2));
        assertEquals(excepted,actual);
    }

    @Test
    void asn_2(){
        exec = new MRExecution();
        exec.execute(def_2);
        exec.execute(asn_1);
        exec.execute(asn_2);
        exec.execute(asn_3);
        MRValue A_actual = exec.get_from_cache("A");
        MRValue A_excepted = new MRValue(new Matrix(matrix_2x2));
        MRValue D1_actual = exec.get_from_cache("d1");
        MRValue D1_excepted = new MRValue(5.0);
        MRValue D2_actual = exec.get_from_cache("d2");
        MRValue D2_excepted = new MRValue(1.0);

        assertEquals(A_excepted,A_actual);
        assertEquals(D1_excepted,D1_actual);
        assertEquals(D2_excepted,D2_actual);
    }

    @Test
    void asn_3(){
        String e1,e2,e3,e4,e5,e6;
        exec = new MRExecution();
        e1=exec.execute(def_2);
        e2=exec.execute(asn_1);
        e3=exec.execute(asn_2);
        e4=exec.execute(asn_3);
        e5=exec.execute(asn_4);
        e6=exec.execute(asn_5);
        MRValue A_actual = exec.get_from_cache("A");
        MRValue A_excepted = new MRValue(new Matrix(matrix_2x2).dot(4));
        MRValue D1_actual = exec.get_from_cache("d1");
        MRValue D1_excepted = new MRValue(4.0);
        MRValue D2_actual = exec.get_from_cache("d2");
        MRValue D2_excepted = new MRValue(1.0);
        System.out.println(e1 + '\n' + e2 + '\n' + e3 + '\n' + e4 + '\n' + e5 + '\n' + e6 + '\n');
        assertEquals(A_excepted,A_actual);
        assertEquals(D1_excepted,D1_actual);
        assertEquals(D2_excepted,D2_actual);
    }

    @Test
    void asn_4() throws InvalidMatrixException {
        exec = new MRExecution();
        String e1,e2,e3,e4;
        String d = "def A,B,RES";
        String asnA = "asn A= mtx [1,2|3,4]";
        String asnB = "asn B= mtx [1,2|3,4]";
        String asnRES = "asn RES= dot A B";
        Matrix excepted = new Matrix(matrix_2x2);
        excepted = excepted.dot(excepted);

        e1 = exec.execute(d);
        e2 = exec.execute(asnA);
        e3 = exec.execute(asnB);
        e4 = exec.execute(asnRES);
        Matrix actual = (Matrix) exec.get_from_cache("RES").v();
        assertEquals(excepted,actual);
    }

    @Test
    void asnp_1() {
        exec = new MRExecution();
        String def = "def d1";
        String e1,e2;
        e1 = exec.execute(def);
        e2 = exec.execute(asnp_1);
        Double excepted = 3.0;
        Double actual = (Double) exec.get_from_cache("d1").v();
        assertEquals(excepted,actual);
    }

    @Test
    void asnp_2() {
        exec = new MRExecution();
        String e1,e2;
        e1 = exec.execute(def_1);
        e2 = exec.execute(asnp_2);
        double[][] excepted_values = {{1,0},{0,1}};
        Matrix excepted = new Matrix(excepted_values);
        Matrix actual = (Matrix) exec.get_from_cache("A").v();
        assertEquals(excepted,actual);
    }

    @Test
    void asnp_3() {
        exec = new MRExecution();
        String e1,e2,e3;
        e1 = exec.execute(def_1);
        e3 = exec.execute(asn_1);
        e3 = exec.execute(asnp_3);
        double[][] excepted_values = {{-2,-4},{-6,-8}};
        Matrix excepted = new Matrix(excepted_values);
        Matrix actual = (Matrix) exec.get_from_cache("A").v();
        assertEquals(excepted,actual);
    }
}
