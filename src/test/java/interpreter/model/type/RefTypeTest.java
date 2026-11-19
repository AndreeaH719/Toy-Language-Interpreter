package interpreter.model.type;

import interpreter.model.value.IValue;
import interpreter.model.value.RefValue;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RefTypeTest {
    @Test
    void defaultTypeTest()
    {
        RefType refType = new RefType(new IntType());
        IValue value = refType.defaultValue();
        assertEquals(new RefValue(0, new IntType()), value);
    }

    @Test
    void defaultTypeNestedTest()
    {
        RefType type = new RefType(new RefType(new IntType()));
        IValue value = type.defaultValue();
        assertEquals(new RefValue(0, new RefType(new IntType())), value);
    }

    @Test
    void equalsTest()
    {
        RefType t1 = new RefType(new IntType());
        RefType t2 = new RefType(new IntType());
        assertEquals(t1,t2);
    }

    @Test
    void eqaulsNestedTest()
    {
        RefType t1 = new RefType(new RefType(new IntType()));
        RefType t2 = new RefType(new RefType(new IntType()));
        assertEquals(t1,t2);
    }
}
