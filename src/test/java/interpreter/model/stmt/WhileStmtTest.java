package interpreter.model.stmt;

import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.exp.*;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IntValue;
import interpreter.repository.Repository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class WhileStmtTest {
    private PrgState state;

    @BeforeEach
    void setUp() {
        state = PrgState.of(new NopStmt());
    }
    @Test
    void runZeroTimes() throws Exception
    {
        var stmt = new WhileStmt(new ValueExp(new BoolValue(false)),
                new PrintStmt(new ValueExp(new IntValue(1))));
        stmt.execute(state);
        assertFalse(state.getExeStack().isEmpty());
    }

    @Test
    void runOneTime() throws Exception
    {
        state.getSymTable().put("v", new BoolValue(true));

        IStmt stmt = new WhileStmt(new VarExp("v"), new AssignStmt("v", new ValueExp(new BoolValue(false))));
        stmt.execute(state);
        state.getExeStack().pop().execute(state);
        state.getExeStack().pop().execute(state);
        assertEquals(new BoolValue(false), state.getSymTable().lookup("v"));
    }

    @Test
    void runsNTimes() throws Exception {
        state.getSymTable().put("v", new IntValue(3));
        IStmt stmt = new WhileStmt(new RelationalExp(RelOp.GT, new VarExp("v"), new ValueExp(new IntValue(0))), new AssignStmt("v", new ArithExp(ArithOp.SUB, new VarExp("v"), new ValueExp(new IntValue(1)))));
        stmt.execute(state);
        while (!state.getExeStack().isEmpty()) {
            state.getExeStack().pop().execute(state);
        }
        assertEquals(new IntValue(0), state.getSymTable().lookup("v"));
    }

    @Test
    void nonBooleanCond()
    {
        IStmt stmt = new WhileStmt(new ValueExp(new IntValue(1)), new NopStmt());
        assertThrows(StatementException.class,()-> stmt.execute(state));
    }
}
