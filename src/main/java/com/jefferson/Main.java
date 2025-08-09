package com.jefferson;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        CustomStringBuilder csb = new CustomStringBuilder("a");
        csb.append("b");
        csb.append("c");
        csb.append("d");
        csb.delete(1, 2);
        csb.insert(1, "y");
        csb.reverse();

        for(int i = 0; i < 7; i++) {
            System.out.println(csb.toString());
            csb.undo();
        }
    }
}