package interpreter.model;


import interpreter.exceptions.ADTException;
import interpreter.exceptions.StatementException;
import interpreter.model.adt.*;
//import interpreter.model.statement.NopStmt;
import interpreter.model.stmt.IStmt;
import interpreter.model.stmt.NewStmt;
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
        PrgState state = PrgState.of(new NopStmt());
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

    @Test
    void distinctIds()
    {
        PrgState p1 = PrgState.of(new NopStmt());
        PrgState p2 = PrgState.of(new NopStmt());
        assertNotEquals(p1.getId(), p2.getId());
    }

    @Test
    void oneStepTest() throws ADTException
    {
        PrgState p = PrgState.of(new NopStmt());
        p.getExeStack().pop();
        assertThrows(StatementException.class, ()->p.oneStep());
    }
}
