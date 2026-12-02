package language;

import language.exception.MRException;
import mth.Matrix;
import mth.exception.InvalidMatrixException;

import java.util.LinkedList;

public class MatrixBuilder {
    private static final char START = '[';
    private static final char END = ']';
    private static final char DOT = '.';
    private static final char SEP = '|';
    private static final char COMMA = ',';

    public MRValue build(String ms) {
        if (!ms.startsWith(Character.toString(START))) return null;
        if (!ms.endsWith(Character.toString(END))) return null;

        double[][] val;
        int[] dim;
        int nrow,ncol,len,val_d_index;
        boolean next_val = false;
        LinkedList<Double> val_d;

        dim = get_dim(ms);
        nrow = dim[0];
        ncol = dim[1];
        val = new double[nrow][ncol];
        val_d = new LinkedList<>();
        len = ms.length();
        val_d_index = 0;

        for (int i = 1; i < len; i++) { //'[' & ']' already checked
            char c = ms.charAt(i);
            if (char_is_digit(c) && !next_val){
                val_d.add(get_value(ms,i));
                next_val = true;
            }
            if (c == SEP || c == COMMA || c == END) next_val = false;
        }

        for (int row = 0; row < nrow; row++) {
            for (int col = 0; col < ncol; col++) {
                val[row][col] = val_d.get(val_d_index);
                val_d_index++;
            }
        }

        return new MRValue(new Matrix(val));
    }

    /**
     * check how many rows and columns there are in the matrix
     * @param ms a string that create a matrix (exemple : "[1,2|3,4]")
     * @return [nrow,ncol]
     */
    private int[] get_dim(String ms){
        int[] res = new int[2];
        boolean stop_counting_col = false;
        for (int i = 0; i < ms.length(); i++) {
            if (match_excepted_char(SEP,ms.charAt(i))){
                stop_counting_col = true;
                res[0]++;
            }
            if (!stop_counting_col && ms.charAt(i) == COMMA) res[1]++;
        }
        res[0]++; //nrow = number_of_COMMA()+1
        res[1]++; //ncol = number_of_SEP()+1
        return res;
    }

    private double get_value(String ms,int index){
        String val = "";
        for (int i = index; ms.charAt(i) != COMMA || ms.charAt(i) != SEP || ms.charAt(i) != END; i++){
            char c = ms.charAt(i);
            if (char_is_digit(c) || c == DOT) val += c;
            else break;
        }
        return Double.parseDouble(val);
    }

    private boolean match_excepted_char(char excepted,char actual){
        return actual == excepted;
    }

    private boolean char_is_digit(char c){
        return Character.isDigit(c);
    }
}
