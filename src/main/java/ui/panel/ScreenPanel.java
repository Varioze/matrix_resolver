package ui.panel;

import language.MRValue;
import mth.Matrix;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.text.*;
import java.awt.*;
import java.util.Arrays;

public class ScreenPanel extends JPanel {

    private final JPanel card_container;

    //GRIDBAGCONSTRAINTS
    private GridBagConstraints gbc = new GridBagConstraints();

    public ScreenPanel(){
        super();
        this.setPreferredSize(new Dimension(600,400));
        this.setBackground(Color.DARK_GRAY);
        this.setFocusable(false);

        //BORDER
        Border b0 = BorderFactory.createLineBorder(Color.WHITE,0);
        TitledBorder b = BorderFactory.createTitledBorder(b0,"Screen",0,0,new Font(Font.MONOSPACED,Font.PLAIN,16));
        b.setTitleColor(Color.GREEN);
        this.setBorder(b);
        //

        //LAYOUT
        BorderLayout layout = new BorderLayout();
        this.setLayout(layout);
        //

        //CONTAINER
        this.card_container = new JPanel();
        this.card_container.setBackground(Color.LIGHT_GRAY);
        //this.card_container.setLayout(new GridLayout(2,2));
        GridBagLayout lay = new GridBagLayout();
        gbc = new GridBagConstraints();
        gbc.weightx = 1;
        gbc.weighty = 1;
        this.card_container.setLayout(lay);
        JScrollPane scroll = new JScrollPane(card_container);
        scroll.setBorder(null);
        scroll.setBackground(Color.LIGHT_GRAY);
        this.add(scroll,BorderLayout.CENTER);

    }

    public void add_var_to_screen(String k,MRValue v){
        JPanel card = create_card(k,v);
        this.card_container.add(card,gbc);
        int cur_gbc_x = gbc.gridx;
        if (cur_gbc_x < 2){
            gbc.gridx++;
        }
        else {
            gbc.gridx = 0;
            gbc.gridy++;
        }
        this.updateUI();
    }

    private JPanel create_card(String k,MRValue v){
        JPanel cont = new JPanel();
        BorderLayout layout = new BorderLayout();
        cont.setLayout(layout);
        cont.setBackground(Color.DARK_GRAY);

        JTextPane display = new JTextPane();
        display.setFocusable(true);
        display.setEditable(false);
        display.setBackground(Color.LIGHT_GRAY);
        display.setForeground(Color.BLACK);
        set_display_style(display);
        String txt = (v.v() instanceof Matrix)? format_toString(v.toString()) : v.toString();
        display.setText(txt);
        final int TXT_SIZE = 16;
        JScrollPane p = new JScrollPane(display);
        Border b0 = BorderFactory.createLineBorder(Color.LIGHT_GRAY,0);
        TitledBorder b = BorderFactory.createTitledBorder(
                b0,
                (v.v() instanceof Matrix)? "Matrix : " + k : "Number : " + k,
                0,0,
                new Font(Font.MONOSPACED,Font.PLAIN,TXT_SIZE)
        );
        b.setTitleColor(Color.GREEN);
        p.setBorder(b);
        if (v.v() instanceof Double)
            p.setPreferredSize(new Dimension(("Number : " + k).length()*TXT_SIZE,TXT_SIZE*5));

        p.setBackground(Color.DARK_GRAY);

        cont.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY,1));
        cont.add(p,BorderLayout.CENTER);

        return cont;
    }

    public void reset(){
        card_container.removeAll();
        this.updateUI();
    }
    private void set_display_style(JTextPane display){
        SimpleAttributeSet attributes = new SimpleAttributeSet();
        StyleConstants.setAlignment(
                attributes,
                StyleConstants.ALIGN_LEFT);
        StyleConstants.setFontSize(attributes,25);
        StyleConstants.setFontFamily(attributes, "Monospaced");
        StyledDocument doc = display.getStyledDocument();
        doc.setParagraphAttributes(0,doc.getLength(),attributes,true);
        display.setDocument(doc);
    }

    private int[] get_col_width(String m){
        int[] result;
        int nb_col=1,len = m.length();
        for (int i = 0; i < len; i++) {
            char c = m.charAt(i);
            if (c == '|') {
                break;
            }
            if (c == ','){
                nb_col++;
            }
        }

        result = new int[nb_col];
        String tmp = "";
        Arrays.fill(result,0);
        int col_index=0;
        for (int i = 0; i < len; i++) {
            char c = m.charAt(i);
            if (c == '|' || c == ',' || i == len -1){
                tmp+=c;
                result[col_index] = Math.max(tmp.length(),result[col_index]);
                tmp = "";
                col_index = (col_index == nb_col-1)? 0 : col_index+1;
            }
            else
                tmp+=c;
        }
        return result;
    }

    private String indent(String s, int width){
        StringBuilder result = new StringBuilder();
        int total_offset,d,l;

        total_offset = width - s.length();
        d = total_offset - total_offset/2;
        l = total_offset - d;
        result.repeat(" ", Math.max(0, l));
        result.append(s);
        result.repeat(" ", Math.max(0, d));
        return result.toString();
    }

    private String format_toString(String m){
        int[] w = get_col_width(m);
        int nb_row = 1;
        String result = "";
        int len = m.length(),w_index=0;
        String cur_val = "";

        for (int i = 0; i < len; i++) {
            char c = m.charAt(i);
            if (c == '|'){
                result += indent(cur_val,w[w_index]) + '\n';
                cur_val = "";
                w_index = (w_index == w.length-1)? 0 : w_index+1;
                nb_row++;
            }
            else if (c == ','){
                result += indent(cur_val,w[w_index]) + "  ";
                cur_val = "";
                w_index = (w_index == w.length-1)? 0 : w_index+1;
            }
            else {
                cur_val += c;
                if (i == len -1)
                    result += indent(cur_val,w[w_index]);
            }
        }
        return add_border(result,nb_row);
    }

    private String add_border(String s, int nb_row){
        if (nb_row == 1) return "[" + s + "]";

        String result = "⎡";
        int cur_row = 1;
        int len = s.length();

        for (int i = 0; i < len; i++) {
            char c = s.charAt(i);
            if (c == '\n'){

                result +=
                        ((cur_row == 1)? "⎤" : "⎢") +
                        '\n' +
                        ((cur_row == nb_row-1)? "⎣" : "⎢");

                cur_row++;
            }
            else {
                result +=
                        c + ((i == len-1)? "⎦" : "");
            }
        }
        return result;
    }


    public void clear_screen(){
        gbc = new GridBagConstraints();
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.gridx = 0;
        gbc.gridy = 0;
        card_container.removeAll();
    }
}
