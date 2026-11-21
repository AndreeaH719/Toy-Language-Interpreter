package interpreter.model.stmt;

import interpreter.exceptions.ADTException;
import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.exp.ValueExp;
import interpreter.model.type.IntType;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IntValue;
import interpreter.model.value.RefValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLRecoverableException;

import static org.junit.jupiter.api.Assertions.*;


public class WriteHeapStmtTest {
    private PrgState state;

    @BeforeEach
    void setUp() {
        state = PrgState.of(new NopStmt());
    }
    @Test
    void varNotDeclared()
    {
        var stmt = new WriteHeapStmt("o", new ValueExp(new IntValue(81)));
        assertThrows(StatementException.class, () ->stmt.execute(state));
    }

    @Test
    void varNotRef()
    {
        state.getSymTable().put("o", new IntValue(81));
        var stmt = new WriteHeapStmt("o", new ValueExp(new IntValue(1)));
        assertThrows(StatementException.class,()->stmt.execute(state));
    }

    @Test
    void invalidAddress()
    {
        state.getSymTable().put("o", new RefValue(100, new IntType()));
        var stmt = new WriteHeapStmt("o", new ValueExp(new IntValue(81)));
        assertThrows(ADTException.class,() -> stmt.execute(state));
    }

    @Test
    void typeMismatch() throws MyException
    {
        int addr = state.getHeap().allocate(new IntValue(10));
        state.getSymTable().put("p", new RefValue(addr, new IntType()));
        var stmt = new WriteHeapStmt("p", new ValueExp(new BoolValue(true)));
        assertThrows(StatementException.class, () -> stmt.execute(state));
    }
}
