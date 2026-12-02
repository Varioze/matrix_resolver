package language;

import language.exception.MRException;

public class DoubleBuilder {

    public MRValue build(String ms) {
        try {
            MRValue res = new MRValue(Double.parseDouble(ms));
            return res;
        } catch (NumberFormatException e){
            System.out.println(e);
        }
        return null;
    }
}
