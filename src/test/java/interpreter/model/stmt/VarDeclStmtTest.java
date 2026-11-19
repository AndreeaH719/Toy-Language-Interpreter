package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyHeap;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import interpreter.model.type.IntType;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VarDeclStmtTest {
    private PrgState state;

    @BeforeEach
    void setUp()
    {
        state = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(), new MyDictionary<>(), new MyHeap(),new NopStmt());
    }

    @Test
    void declare_var() throws MyException
    {
        IStmt stmt = new VarDeclStmt("a", new IntType());

        stmt.execute(state);

        assertTrue(state.getSymTable().isDefined("a"));
        assertEquals(new IntValue(0), state.getSymTable().lookup("a"));
    }

    @Test
    void redeclare_var() throws MyException
    {
        state.getSymTable().put("a", new IntValue(0));

        IStmt stmt = new VarDeclStmt("a", new IntType());

        assertThrows(StatementException.class, () -> stmt.execute(state));
    }
}
