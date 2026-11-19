package interpreter.model.stmt;

import interpreter.exceptions.ExpressionException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyHeap;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import interpreter.model.exp.ArithExp;
import interpreter.model.exp.ArithOp;
import interpreter.model.exp.ValueExp;
import interpreter.model.exp.VarExp;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PrintStmtTest {
    private PrgState state;

    @BeforeEach
    void setUp()
    {
        state = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(),new MyDictionary<>(), new MyHeap(), new NopStmt());
    }

    @Test
    void undefined_var()
    {
        IStmt stmt = new PrintStmt(new VarExp("a"));
        assertThrows(ExpressionException.class, () -> stmt.execute(state));
    }

    @Test
    void division_by_zero()
    {
        IStmt stmt = new PrintStmt(new ArithExp(ArithOp.DIV, new ValueExp(new IntValue(81)), new ValueExp(new IntValue(0))));
        assertThrows(ExpressionException.class, () ->stmt.execute(state));
    }
}
