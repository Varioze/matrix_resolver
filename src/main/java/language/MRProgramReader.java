package language;

import language.commands.MRCommand;
import language.exception.MRException;
import language.function.MRFunction;

import java.util.ArrayList;

public class MRProgramReader {

    private MRReader reader;

    public MRProgramReader(){
        reader = new MRReader();
    }

    public MRFunction read(String prg) throws MRException {
        final char SEP = ';';
        StringBuilder cur_line = new StringBuilder();
        ArrayList<MRInstruction> instrs = new ArrayList<>();

        String[] decomp = decomp(prg);
        String header = decomp[0];
        String prog = decomp[1];
        String name = get_name(header);
        int nb_param = get_nb_params(header);
        final int LEN = prog.length();

        for (int i = 0; i < LEN; i++) {
            char c = prog.charAt(i);
            if (c == SEP){
                MRCommand cmd;
                String[] vars;
                MRExpression expr;

                cmd = reader.getCommand(cur_line.toString());
                expr = reader.getExpression(cur_line.toString());
                vars = reader.getVariables(cur_line.toString());

                instrs.add(new MRInstruction(cmd,expr,vars));
                cur_line = new StringBuilder();
            } else {
                if (c != '\n')
                    cur_line.append(c);
            }
        }

        return new MRFunction(name,nb_param,instrs);
    }

    private String get_name(String header) throws MRException{
        final int LEN = header.length();
        final String NAME_MARK = "//NAME:";
        if (!header.startsWith(NAME_MARK)) throw new MRException("File need to start with " + '"' + NAME_MARK + '"');
        StringBuilder name = new StringBuilder();
        for (int i = NAME_MARK.length(); i < LEN; i++) {
            char c = header.charAt(i);
            if (c == '\n') break;
            if (c != ' '){
                name.append(c);
            }
        }
        return name.toString();
    }

    private int get_nb_params(String header) throws MRException{
        int LEN = header.length();
        final String NB_PARAM_MARK = "//PARAM:";
        StringBuilder first_line = new StringBuilder();
        for (int i = 0; i < LEN; i++) {
            char c = header.charAt(i);
            first_line.append(c);
            if (c == '\n') break;
        }
        StringBuilder params_string = new StringBuilder();

        String header_without_name = header.substring(first_line.length());
        LEN = header_without_name.length();

        if (!header_without_name.startsWith(NB_PARAM_MARK)) throw new MRException("Name declaration need be seconded by " + '"' + NB_PARAM_MARK + '"');
        for (int i = NB_PARAM_MARK.length(); i < LEN; i++) {
            char c = header_without_name.charAt(i);
            if (c == '\n') break;
            if (Character.isDigit(c)) {
                params_string.append(c);
            }
        }
        try {
            return Integer.parseInt(params_string.toString());
        }catch (NumberFormatException e){
            throw new MRException("Invalid parameters number format");
        }
    }

    private String get_header(String prg){
        final int LEN = prg.length();
        final String HEADER_MARK = "//";
        StringBuilder header = new StringBuilder();
        StringBuilder cur_line = new StringBuilder();

        for (int i = 0; i < LEN; i++) {
            char c = prg.charAt(i);
            cur_line.append(c);
            if (c == '\n') {
                if (cur_line.toString().startsWith(HEADER_MARK)){
                    header.append(cur_line);
                    cur_line = new StringBuilder();
                } else {
                    return header.toString();
                }
            }
        }
        if (cur_line.toString().startsWith(HEADER_MARK))
            header.append(cur_line);
        return header.toString();
    }

    private String[] decomp(String prg) {
        String header = get_header(prg);
        String prog = prg.substring(header.length());

        return new String[]{header,prog};
    }
}
