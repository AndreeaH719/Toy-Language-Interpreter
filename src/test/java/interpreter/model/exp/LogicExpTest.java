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

public class LogicExpTest {
    private IDictionary<String, IValue> symTable;
    private IHeap heap;

    @BeforeEach
    void setUp()
    {
        symTable = new MyDictionary<>();
    }

    @Test
    void and_return() throws MyException
    {
        IExp exp = new LogicExp(LogicOp.AND, new ValueExp(new BoolValue(true)),
                new ValueExp(new BoolValue(false)));

        assertEquals(new BoolValue(false), exp.eval(symTable,heap));
    }

    @Test
    void or_return() throws MyException
    {
        IExp exp = new LogicExp(LogicOp.OR, new ValueExp(new BoolValue(true)), new ValueExp(new BoolValue(false)));
        assertEquals(new BoolValue(true), exp.eval(symTable,heap));
    }

    @Test
    void wrong_var()
    {
        IExp exp = new LogicExp(LogicOp.AND, new ValueExp(new IntValue(81)), new ValueExp(new BoolValue(true)));
        assertThrows(ExpressionException.class, () -> exp.eval(symTable,heap));
    }
}
