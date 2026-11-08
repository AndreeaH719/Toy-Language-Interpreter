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
        v1 = new StringValue("abc");
        v2 = new StringValue("abc");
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
    void notEqualTest()
    {
        StringValue v3 = new StringValue("a");
        StringValue v4 = new StringValue("b");
        assertNotEquals(v3,v4);
    }

    @Test
    void equalsTest()
    {
        assertEquals(v1, v2);
    }

    @Test
    void toStringTest()
    {
        assertEquals("\"abc\"", v1.toString());
    }
}
