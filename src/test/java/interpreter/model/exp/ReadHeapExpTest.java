package interpreter.model.exp;

import interpreter.exceptions.ADTException;
import interpreter.exceptions.ExpressionException;
import interpreter.model.PrgState;
import interpreter.model.stmt.NopStmt;
import interpreter.model.type.IntType;
import interpreter.model.value.IntValue;
import interpreter.model.value.RefValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ReadHeapExpTest {
    private PrgState state;

    @BeforeEach
    void setUp() {
        state = PrgState.of(new NopStmt());
    }
    @Test
    void expNotReference()
    {
        var exp = new ReadHeapExp(new ValueExp(new IntValue(81)));
        assertThrows(ExpressionException.class,() -> exp.eval(state.getSymTable(), state.getHeap()));
    }

    @Test
    void invalidAddress()
    {
        var exp = new ReadHeapExp(new ValueExp(new RefValue(100, new IntType())));
        assertThrows(ExpressionException.class, () -> exp.eval(state.getSymTable(), state.getHeap()));
    }
}
