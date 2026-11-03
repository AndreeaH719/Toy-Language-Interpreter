package interpreter.model.value;

import interpreter.model.adt.MyDictionary;
import interpreter.model.type.StringType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringValueTest {
    private StringValue v1;
    private StringValue v2;

    @BeforeEach
    void setUp()
    {
        v1 = new StringValue("");
        v2 = new StringValue("");
    }

    @Test
    void same_value_type()
    {
        StringValue v = new StringValue("");
        assertEquals(new StringType(), v.getType());
    }

    @Test
    void hashCodeTest()
    {

        assertEquals(v1.hashCode(), v2.hashCode());
    }

    @Test
    void equalsTest()
    {
        assertTrue(v1.equals(v2));
    }
}
