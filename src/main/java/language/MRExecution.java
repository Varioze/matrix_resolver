package language;

import language.commands.MRCommand;
import language.exception.MRException;
import language.operators.MROperator;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MRExecution {

    private final Map<String, MRValue> cache;

    private final MRLibrary lib;

    public static final String OK = "OK -> Execution de ";
    public static final String FAILED = "FAILED -> ";

    /**
     * when a value is NULL
     */
    private final String NULL = "/0";

    /**
     * Separator when decomposing a command
     */
    private final char SEP = '^';

    public MRExecution(){
        cache = new HashMap<>();
        lib = new MRLibrary();
    }

    public String execute(String line) {
        String[] decomp = read(line);
        if (decomp == null) return "Failed to decompose the command : " + line;

        MRCommand cmd = lib.get_cmd(decomp[0]);
        String[] vars = null;
        MROperator op = null;
        String[] args = null;

        if (!decomp[1].equals(this.NULL)) {
            int nb_vars = get_nb_SEP(decomp[1])+1;

            vars = new String[nb_vars];
            Arrays.fill(vars, "");
            int vars_index = 0;
            for (int i = 0; i < decomp[1].length(); i++) {
                char c = decomp[1].charAt(i);
                if (c != SEP) {
                    vars[vars_index] += c;
                } else
                    vars_index++;
            }
        }

        if (!decomp[2].equals(this.NULL))
            op = lib.get_op(decomp[2]);

        if (!decomp[3].equals(this.NULL)){
            int nb_args = get_nb_SEP(decomp[3])+1;
            args = new String[nb_args];
            Arrays.fill(args,"");

            int args_index = 0;
            for (int i = 0; i < decomp[3].length(); i++) {
                char c = decomp[3].charAt(i);
                if (c != SEP) {
                    args[args_index] += c;
                } else args_index++;
            }
        }

        if (op != null){
            try {
                cmd.execute(cache, op.compute(cache, args), vars);
                return "OK -> Execution de " +'"'+line+'"';
            } catch (Exception e){
                e.printStackTrace();
                return "FAILED -> " + e.toString();
            }
        }
        try {
            cmd.execute(cache, null, vars);
            return "OK -> Execution de " +'"'+line+'"';
        } catch (Exception e){
            e.printStackTrace();
            return "FAILED -> " + e.toString();
        }

    }

    /**
     * Decompose a command into a String[] = {cmd,vars,op,args}
     * @param line MR command
     * @return String[]
     */
    private String[] read(String line){
        int len = line.length();
        if (len < 3) return null;
        if (contains_forbidden_value(line)) return null;

        String cmd = "",var = "",op = "", args = "";

        String[] decomp = get_cmd(line);
        cmd = decomp[0];

        if (!lib.is_cmd_valid(cmd)) return null;

        decomp = get_var(decomp[1]);
        var = decomp[0];
        if (var.isEmpty()) var = NULL;

        decomp = get_op(decomp[1]);
        op = decomp[0];
        if (op.isEmpty()) op = NULL;
        else if (!lib.is_op_valid(op)) return null;


        args = get_args(decomp[1]);
        if (args.isEmpty()) args = NULL;

        String[] result = new String[4];
        result[0] = cmd;
        result[1] = var;
        result[2] = op;
        result[3] = args;
        return result;
    }

    private int get_nb_SEP(String s){
        int len = s.length();
        int nb_sep=0;
        for (int i = 0; i < len; i++) {
            char c = s.charAt(i);
            if (c == SEP)
                nb_sep++;
        }
        return nb_sep;
    }

    private String[] get_var(String line){
        String[] res = new String[2];
        String var="";
        int beginindex=-1;
        boolean fst_space_checked = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '=') {
                beginindex = i+1;
                break;
            }
            if (c == ' ' && !fst_space_checked)
                fst_space_checked = true;
            else if (c == ',')
                var += SEP;
            else
                var+=c;
        }
        if (beginindex == -1) beginindex = line.length();
        res[0] = var;
        res[1] = line.substring(beginindex);
        return res;
    }

    private boolean contains_forbidden_value(String line){
      return line.contains(NULL) || line.contains(String.valueOf(SEP));
    };

    /**
     * Seek the cmd in a line and return a String[2] where String[0] = cmd & String[line.length()] = line/cmd
     * @param line a command
     * @return a String[]
     */
    private String[] get_cmd(String line){
        String[] res =new String[2];

        String cmd = "";
        for (int i = 0; i < 3; i++) {
            cmd+=line.charAt(i);
        }
        res[0] = cmd;
        res[1] = line.substring(3);
        return res;
    }

    /**
     * Seek an operator in a command
     * @param line a command
     * @return String[]
     */
    private String[] get_op(String line){
        String[] res = new String[2];

        String op = "";
        int beginindex = 0;
        for (int i = 0; i < line.length(); i++) {
            if (op.length() == 3){
                beginindex=i;
                break;
            }
            char c = line.charAt(i);
            if (c != ' ')
                op+=c;
        }
        res[0] = op;
        res[1] = line.substring(beginindex);
        return res;
    }

    /**
     * Seek arguments in a command
     * @param line a command
     * @return a String
     */
    private String get_args(String line){
        String args = "";
        boolean fst_space_checked = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == ' ' && !fst_space_checked){
                fst_space_checked = true;
            } else if (c == ' ')
                args+=SEP;
            else
                args+=c;
        }

        return args;
    }

    public boolean is_defined(String key){
        return cache.containsKey(key);
    }

    public MRValue get_from_cache(String key){
        return cache.get(key);
    }

}
