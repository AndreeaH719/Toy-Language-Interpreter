package interpreter.model.adt;

import interpreter.exceptions.ADTException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class MyListTest {
    private MyList<Integer> list;

    @BeforeEach
    void setUp()
    {
        list = new MyList<>();
    }

    @Test
    void add_get() throws ADTException
    {
        list.add(81);
        list.add(3);

        assertEquals(81, list.get(0));
        assertEquals(3, list.get(1));
    }

    @Test
    void size_no_of_el()
    {
        list.add(16);
        list.add(18);
        assertEquals(2, list.size());
    }

    @Test
    void invalid_index()
    {
        assertThrows(ADTException.class, () -> list.get(0));
    }

    @Test
    void toListTest()
    {
        list.add(8);
        list.add(1);
        list.add(12);
        assertEquals(List.of(8,1,12), list.toList());
    }

    @Test
    void concurrentTest() throws InterruptedException
    {
       MyList<Integer> d = new MyList<>();
        Thread t1 = new Thread(() ->{
            for(int i = 0;i < 100; i++)
                d.add(i);
        });
        Thread t2 = new Thread(() ->{
            for(int i = 0;i < 100; i++)
                d.add(i);
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        assertEquals(200, d.toList().size());

    }
}
