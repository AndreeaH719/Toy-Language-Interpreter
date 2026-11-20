package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyHeap;
import interpreter.model.exp.ValueExp;
import interpreter.model.type.IntType;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IValue;
import interpreter.model.value.IntValue;
import interpreter.model.value.RefValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class NewStmtTest {
    private MyHeap heap;
    private MyDictionary<String, IValue> sym;
    private PrgState state;

    @BeforeEach
    void setUp()
    {
        heap = new MyHeap();
        sym = new MyDictionary<>();
        state = PrgState.of(new NopStmt());
    }

    @Test
    void varNotDeclared()
    {
        var stmt = new NewStmt("o", new ValueExp(new IntValue(81)));
        assertThrows(StatementException.class, ()->stmt.execute(state));
    }

    @Test
    void varNotRreference()
    {
        state.getSymTable().put("o", new IntValue(81));
        var stmt = new NewStmt("o", new ValueExp(new IntValue(8)));
        assertThrows(StatementException.class, ()->stmt.execute(state));
    }

    @Test
    void typeMismatch()
    {
        state.getSymTable().put("o", new RefValue(0, new IntType()));
        var stmt = new NewStmt("o", new ValueExp(new BoolValue(true)));
        assertThrows(StatementException.class, () ->stmt.execute(state));
    }
}
