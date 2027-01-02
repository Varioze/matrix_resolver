package language;

import language.commands.MRCommand;
import language.exception.MRException;

import java.util.ArrayList;
import java.util.Arrays;

public class MRReader {

    public static final String SEP = "^";

    public MRExpression getExpression(String line){
        if (line.isEmpty()) return new MRExpression();

        int expr_index=0;
        char c_first_it = ' ';
        int line_length = line.length();

        //iterate through the line to find the beginning of the expression
        for (int i = 0; i < line_length; i++) {
            c_first_it = line.charAt(i);
            if (c_first_it == '='){
                expr_index = i;
                break;
            }
        }
        if (c_first_it != '=') return new MRExpression();

        //iterate through the line to find the operator
        String op = "";
        for (int i = expr_index; i < line_length; i++) {
            char c = line.charAt(i);
            if (c == ' '){
                if (!op.isEmpty()){
                    break;
                }
            }
            if (c != '=' && c != ' ' && c != '(' && c != ')'){
                op += c;
            }
            expr_index++;
        }

        //iterate through the line to find arguments
        String args_string = "";
        int nb_open_parentheses = 0;
        int nb_closed_parentheses = 0;
        //expr_index++; //the character after an operator is always a space (' ')
        boolean allow_space = false;
        boolean allow_open_parenthese = false;
        boolean allow_closed_parenthese = false;
        int nb_args = 0;

        for (int i = expr_index; i < line_length; i++) {
            char c = line.charAt(i);
            if (c == '('){
                allow_space = true;
                nb_open_parentheses ++;
                args_string+= (allow_open_parenthese)? c : "";
                allow_open_parenthese = true;
                allow_closed_parenthese = true;
            }
            else if (c == ')'){
                nb_closed_parentheses++;
                allow_space = nb_closed_parentheses != nb_open_parentheses;
                args_string+= (allow_closed_parenthese)? c : "";
                allow_closed_parenthese = nb_closed_parentheses == nb_open_parentheses-1;
            }
            else if  (c == ' ' && allow_space)
                args_string += c;
            else if (c == ' '){
                args_string += SEP;
                allow_open_parenthese = false;
                nb_args++;
            }
            else {
                args_string += c;
            }
        }

        //create the arguments list
        String[] args = new String[nb_args];
        Arrays.fill(args,"");
        int args_index = -1; //-1 because args_string will always start with char ' '.
        for (int i = 0; i < args_string.length(); i++) {
            char c = args_string.charAt(i);
            if (SEP.equals(""+c))
                args_index++;
            else
                args[args_index]+=c;
        }

        return new MRExpression(op,args);

    }

    public MRCommand getCommand(String line) throws MRException {
        String cmd_string = "";
        int line_length = line.length();

        for (int i = 0; i < line_length; i++) {
            if (line.charAt(i) == ' ')
                break;
            if (line.charAt(i) != '\r')
                cmd_string+=line.charAt(i);
        }

        return MRLibrary.get_cmd(cmd_string);
    }

    public String[] getVariables(String line){
        String variables_string = "";
        int offset = 0;
        int line_length = line.length();
        int number_of_variables = 1;
        for (int i = 0; i < line_length; i++) {
            char c = line.charAt(i);
            if (c == ' ') break;
            offset++;
        }
        for (int i = offset; i < line_length; i++) {
                char c = line.charAt(i);
                if (c == ','){
                    variables_string += SEP;
                    number_of_variables++;
                }
                else if (c == '='){
                    break;
                }
                else if (c != ' '){
                    variables_string += c;
                }
        }

        String[] vars = new String[number_of_variables];
        Arrays.fill(vars,"");
        int current_index = 0;
        for (int i = 0; i < variables_string.length(); i++) {
            char c = variables_string.charAt(i);
            if (SEP.equals(""+c))
                current_index++;
            else
                vars[current_index] += c;
        }

        return vars;
    }

}
