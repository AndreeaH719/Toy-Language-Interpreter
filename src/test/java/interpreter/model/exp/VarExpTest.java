package interpreter.model.exp;

import interpreter.exceptions.ExpressionException;
import interpreter.exceptions.MyException;
import interpreter.model.adt.IDictionary;
import interpreter.model.adt.IHeap;
import interpreter.model.adt.MyDictionary;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IValue;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VarExpTest {
    private IDictionary<String, IValue> symTable;
    private IHeap heap;
    @BeforeEach
    void setUp()
    {
        symTable = new MyDictionary<>();
    }

    @Test
    void return_value() throws MyException
    {
        symTable.put("a", new IntValue(81));

        IExp exp = new VarExp("a");
        assertEquals(new IntValue(81), exp.eval(symTable, heap));
    }

    @Test
    void undefined_variable()
    {
        IExp exp = new VarExp("b");
        assertThrows(ExpressionException.class, () -> exp.eval(symTable, heap));
    }
}
