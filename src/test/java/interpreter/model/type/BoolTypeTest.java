package interpreter.model.type;

import interpreter.model.value.BoolValue;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BoolTypeTest {
    @Test
    void default_value()
    {
        assertEquals(new BoolValue(false), new BoolType().defaultValue());
    }

    @Test
    void equal_types()
    {
        assertEquals(new BoolType(), new BoolType());
    }

    @Test
    void different_types()
    {
        assertNotEquals(new IntType(), new BoolType());
    }
}
