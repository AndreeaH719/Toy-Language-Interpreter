package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyHeap;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CompStmtTest {
    private PrgState state;

    @BeforeEach
    void setUp()
    {
        state = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(), new MyDictionary<>(),new MyHeap(), new NopStmt());
    }

    @Test
    void ordered_stmt() throws MyException
    {
        state.getExeStack().pop();

        IStmt s1 = new NopStmt();
        IStmt s2 = new NopStmt();

        CompStmt stmt = new CompStmt(s1, s2);

        stmt.execute(state);

        assertSame(s1, state.getExeStack().pop());
        assertSame(s2, state.getExeStack().pop());
    }
}
