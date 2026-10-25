package interpreter.model.value;

import interpreter.model.type.IntType;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IntValueTest {
   @Test
   void same_value_type()
   {
      IntValue value = new IntValue(81);
      assertEquals(new IntType(), value.getType());
   }

}
