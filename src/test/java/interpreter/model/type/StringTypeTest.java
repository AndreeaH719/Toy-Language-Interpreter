package interpreter.model.type;

import interpreter.model.value.StringValue;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StringTypeTest {
    @Test
    void default_value() {assertEquals(new StringValue(""), new StringType().defaultValue());}

    @Test
    void toStringTest()
    {
        assertEquals("string", new StringType().toString());
    }
}
