package interpreter.model.exp;

import interpreter.exceptions.ExpressionException;
import interpreter.exceptions.MyException;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyHeap;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

public class RelationalExpTest {
    @Test
    void ltTest() throws MyException
    {
        IExp exp = new RelationalExp(RelOp.LT, new ValueExp(new IntValue(81)),new ValueExp(new IntValue(90)));
        assertEquals(new BoolValue(true), exp.eval(new MyDictionary<>(), new MyHeap()));
    }

    @Test
    void ltTestFalse() throws MyException
    {
        IExp exp = new RelationalExp(RelOp.LT, new ValueExp(new IntValue(81)),new ValueExp(new IntValue(0)));
        assertEquals(new BoolValue(false), exp.eval(new MyDictionary<>(), new MyHeap()));
    }

    @Test
    void leTest() throws MyException
    {
        IExp exp = new RelationalExp(RelOp.LE, new ValueExp(new IntValue(81)),new ValueExp(new IntValue(90)));
        assertEquals(new BoolValue(true), exp.eval(new MyDictionary<>(), new MyHeap()));
    }

    @Test
    void leTestFalse() throws MyException
    {
        IExp exp = new RelationalExp(RelOp.LE, new ValueExp(new IntValue(81)),new ValueExp(new IntValue(9)));
        assertEquals(new BoolValue(false), exp.eval(new MyDictionary<>(), new MyHeap()));
    }

    @Test
    void eqTest() throws MyException
    {
        IExp exp = new RelationalExp(RelOp.EQ, new ValueExp(new IntValue(81)),new ValueExp(new IntValue(81)));
        assertEquals(new BoolValue(true), exp.eval(new MyDictionary<>(), new MyHeap()));
    }

    @Test
    void eqTestFalse() throws MyException
    {
        IExp exp = new RelationalExp(RelOp.EQ, new ValueExp(new IntValue(81)),new ValueExp(new IntValue(8)));
        assertEquals(new BoolValue(false), exp.eval(new MyDictionary<>(), new MyHeap()));
    }

    @Test
    void neTest() throws MyException
    {
        IExp exp = new RelationalExp(RelOp.NE, new ValueExp(new IntValue(81)),new ValueExp(new IntValue(90)));
        assertEquals(new BoolValue(true), exp.eval(new MyDictionary<>(), new MyHeap()));
    }

    @Test
    void neTestFalse() throws MyException
    {
        IExp exp = new RelationalExp(RelOp.NE, new ValueExp(new IntValue(90)),new ValueExp(new IntValue(90)));
        assertEquals(new BoolValue(false), exp.eval(new MyDictionary<>(), new MyHeap()));
    }

    @Test
    void gtTest() throws MyException
    {
        IExp exp = new RelationalExp(RelOp.GT, new ValueExp(new IntValue(100)),new ValueExp(new IntValue(90)));
        assertEquals(new BoolValue(true), exp.eval(new MyDictionary<>(), new MyHeap()));
    }

    @Test
    void gtTestFalse() throws MyException
    {
        IExp exp = new RelationalExp(RelOp.GT, new ValueExp(new IntValue(10)),new ValueExp(new IntValue(90)));
        assertEquals(new BoolValue(false), exp.eval(new MyDictionary<>(), new MyHeap()));
    }

    @Test
    void geTest() throws MyException
    {
        IExp exp = new RelationalExp(RelOp.GE, new ValueExp(new IntValue(231)),new ValueExp(new IntValue(90)));
        assertEquals(new BoolValue(true), exp.eval(new MyDictionary<>(), new MyHeap()));
    }
    @Test
    void geTestFalse() throws MyException
    {
        IExp exp = new RelationalExp(RelOp.GE, new ValueExp(new IntValue(23)),new ValueExp(new IntValue(90)));
        assertEquals(new BoolValue(false), exp.eval(new MyDictionary<>(), new MyHeap()));
    }

    @Test
    void Op1NotInteger()
    {
        IExp exp = new RelationalExp(RelOp.EQ, new ValueExp(new BoolValue(true)), new ValueExp(new IntValue(81)));
        assertThrows(ExpressionException.class, () -> exp.eval(new MyDictionary<>(), new MyHeap()));
    }

    @Test
    void Op2NotInteger()
    {
        IExp exp = new RelationalExp(RelOp.EQ, new ValueExp(new IntValue(81)), new ValueExp(new BoolValue(true)));
        assertThrows(ExpressionException.class, () -> exp.eval(new MyDictionary<>(), new MyHeap()));
    }


}
