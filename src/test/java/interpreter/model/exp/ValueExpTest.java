package interpreter.model.exp;

import interpreter.exceptions.MyException;
import interpreter.model.adt.IDictionary;
import interpreter.model.adt.MyDictionary;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IValue;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ValueExpTest {
    private IDictionary<String, IValue> symTable = new MyDictionary<>();

    @Test
    void return_intvalue() throws MyException
    {
         IExp exp = new ValueExp(new IntValue(81));
         assertEquals(new IntValue(81), exp.eval(symTable));
    }

    @Test
    void return_boolvalue() throws MyException
    {
        IExp exp = new ValueExp(new BoolValue(true));
        assertEquals(new BoolValue(true), exp.eval(symTable));
    }
}
