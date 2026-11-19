package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyHeap;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import interpreter.model.exp.ValueExp;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class AssignStmtTest {
    private PrgState state;

    @BeforeEach
    void setUp()
    {
        state = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(),new MyDictionary<>(), new MyHeap(), new NopStmt());
    }

    @Test
    void undelcared_value() throws MyException
    {
        IStmt stmt = new AssignStmt("o", new ValueExp(new IntValue(81)));
        assertThrows(StatementException.class, () -> stmt.execute(state));
    }

    @Test
    void wrong_type() throws MyException
    {
        state.getSymTable().put("a", new BoolValue(false));

        IStmt stmt = new AssignStmt("a", new ValueExp(new IntValue(15)));
        assertThrows(StatementException.class, () -> stmt.execute(state));

    }
}
