package interpreter.model;


import interpreter.model.adt.*;
//import interpreter.model.statement.NopStmt;
import interpreter.model.stmt.IStmt;
import interpreter.model.stmt.NopStmt;
import interpreter.model.value.IValue;
import interpreter.model.value.StringValue;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;

import static org.junit.jupiter.api.Assertions.*;

public class PrgStateTest {
    @Test
    void setter_getters()
    {
        PrgState state = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(), new MyDictionary<>(), new NopStmt());

        IStack<IStmt> stack = new MyStack<>();
        IDictionary<String, IValue> dict = new MyDictionary<>();
        IList<IValue> list = new MyList<>();
        IDictionary<StringValue, BufferedReader> fileTable = new MyDictionary<>();

        state.setExeStack(stack);
        state.setSymTable(dict);
        state.setOut(list);
        state.setFileTable(fileTable);

        assertSame(stack, state.getExeStack());
        assertSame(dict, state.getSymTable());
        assertSame(list, state.getOut());
        assertSame(fileTable, state.getFileTable());

    }
}
