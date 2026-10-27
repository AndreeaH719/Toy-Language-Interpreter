package interpreter.model.type;

import interpreter.model.value.IntValue;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IntTypeTest {
    @Test
    void default_value()
    {
        assertEquals(new IntValue(0), new IntType().defaultValue());
    }

    @Test
    void equal_type()
    {
        assertEquals(new IntType(), new IntType());
    }

    @Test
    void different_types()
    {
        assertNotEquals(new IntType(), new BoolType());
    }
}
