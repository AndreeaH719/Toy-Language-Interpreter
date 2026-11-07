package interpreter;

import interpreter.model.adt.IStack;
import interpreter.model.stmt.IStmt;
import interpreter.view.Examples;
import interpreter.view.ExitCommand;
import interpreter.view.view;

import javax.swing.text.View;
import java.util.List;

public class Main {
    public static void main(String[] args)
    {
        List<IStmt> programs = List.of(Examples.EX1, Examples.EX2,
                Examples.EX3, Examples.EX4, Examples.EX5);
    }
}
