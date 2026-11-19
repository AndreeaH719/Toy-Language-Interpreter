package interpreter.model.value;
import interpreter.model.type.IntType;
import interpreter.model.type.RefType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RefValueTest {
    @Test
    void equalsTest()
    {
        RefValue v1 = new RefValue(1, new IntType());
        RefValue v2 = new RefValue(1, new IntType());
        assertEquals(v1,v2);
    }

    @Test
    void getTypeTest()
    {
        RefValue value = new RefValue(1,new IntType());
        assertEquals(new RefType(new IntType()),value.getType());
    }
}
