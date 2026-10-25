package interpreter.model.value;

import interpreter.model.type.BoolType;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoolValueTest {
    @Test
    void same_value_type()
    {
        BoolValue value = new BoolValue(true);

        assertEquals(new BoolType(),value.getType());
    }
}
