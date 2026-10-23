package interpreter.model.adt;

import interpreter.exceptions.ADTException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
}
