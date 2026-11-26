package interpreter.model.adt;

import interpreter.exceptions.ADTException;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.Test;

import java.nio.charset.IllegalCharsetNameException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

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

    @Test
    void concurrentAllocation() throws InterruptedException
    {
        MyHeap heap = new MyHeap();
        Set<Integer> addresses = Collections.synchronizedSet(new HashSet<>());
        Thread t1 = new Thread(() -> {
            for(int i = 0; i < 1000; i++)
                addresses.add(heap.allocate(new IntValue(i)));
        });

        Thread t2 = new Thread(() -> {
            for(int i = 0; i < 1000; i++)
                addresses.add(heap.allocate(new IntValue(i)));
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        assertEquals(2000, addresses.size());

    }
}
