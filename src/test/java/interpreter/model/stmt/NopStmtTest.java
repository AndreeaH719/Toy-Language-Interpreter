package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyHeap;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

public class NopStmtTest {
    @Test
    void nop_test() throws MyException
    {
        PrgState state = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(),new MyDictionary<>(),  new MyHeap(), new NopStmt());
        NopStmt stmt = new NopStmt();
        PrgState result = stmt.execute(state);
        assertSame(state, result);
    }
}
