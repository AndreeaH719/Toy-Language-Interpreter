package interpreter.model.stmt;

import interpreter.exceptions.ExpressionException;
import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyHeap;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import interpreter.model.exp.ValueExp;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class IfStmtTest {
    private PrgState state;

    @BeforeEach
    void setUp()
    {
        state = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(),new MyDictionary<>(), new MyHeap(), new NopStmt());
    }

    @Test
    void not_bool() throws MyException
    {
        state.getExeStack().pop();

        IStmt stmt = new IfStmt(new ValueExp(new IntValue(81)), new NopStmt(), new NopStmt());

        assertThrows(ExpressionException.class, () -> stmt.execute(state));

    }
}
