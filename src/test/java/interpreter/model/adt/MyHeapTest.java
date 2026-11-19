package interpreter.model.adt;

import interpreter.exceptions.ADTException;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class MyHeapTest {
    @Test
    void allocateTest()
    {
        IHeap heap = new MyHeap();
        int a1 = heap.allocate(new IntValue(81));
        int a2 = heap.allocate(new IntValue(8));
        int a3 = heap.allocate(new IntValue(1));
        assertEquals(1, a1);
        assertEquals(2, a2);
        assertEquals(3, a3);
    }

    @Test
    void missingAddress()
    {
        IHeap heap = new MyHeap();
        assertThrows(ADTException.class, () -> heap.get(1));
    }
}
