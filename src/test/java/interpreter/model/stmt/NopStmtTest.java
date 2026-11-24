package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyHeap;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NopStmtTest {
    @Test
    void nop_test() throws MyException
    {
        PrgState state = PrgState.of(new NopStmt());
        NopStmt stmt = new NopStmt();
        Optional<PrgState> result = stmt.execute(state);

        assertTrue(result.isEmpty());
    }
}
