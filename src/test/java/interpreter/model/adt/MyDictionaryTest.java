package interpreter.model.adt;

import interpreter.exceptions.ADTException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MyDictionaryTest {
    private MyDictionary<String, Integer> dictionary;

    @BeforeEach
    void setUp()
    {
        dictionary = new MyDictionary<>();
    }

    @Test
    void put_lookup() throws ADTException
    {
        dictionary.put("op", 81);
        assertEquals(81, dictionary.lookup("op"));
    }

    @Test
    void update() throws ADTException
    {
        dictionary.put("a", 1);
        dictionary.update("a", 2);
        assertEquals(2, dictionary.lookup("a"));
    }

    @Test
    void missing_key()
    {
        assertThrows(ADTException.class, () ->dictionary.lookup("a"));
    }

    @Test
    void removeTest() throws ADTException
    {
        dictionary.put("o", 81);
        dictionary.remove("o");
        assertFalse(dictionary.isDefined("o"));
    }

    @Test
    void removeUndefinedKeyTest()
    {
        assertThrows(ADTException.class,  () -> dictionary.remove("o"));
    }

    @Test
    void toMapTest()
    {
        dictionary.put("o", 1);
        dictionary.put("p", 2);

        Map<String, Integer> map = dictionary.toMap();
        assertEquals(2, map.size());
        assertEquals(1, map.get("o"));
        assertEquals(2, map.get("p"));
    }

    @Test
    void copyTest() throws ADTException
    {
        MyDictionary<String, Integer> d = new MyDictionary<>();
        d.put("o",81);
        d.put("p",9);
        IDictionary<String, Integer>  d1 = d.copy();
        d1.update("o", 1);
        assertEquals(81, d.lookup("o"));
        assertEquals(1, d1.lookup("o"));
    }

    @Test
    void concurrentTest() throws InterruptedException
    {
        MyDictionary<Integer, Integer> d = new MyDictionary<>();
        Thread t1 = new Thread(() ->{
            for(int i = 0;i < 100; i++)
                d.put(i,i);
        });
        Thread t2 = new Thread(() ->{
            for(int i = 100;i < 200; i++)
                d.put(i,i);
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        assertEquals(200, d.toMap().size());

    }
}


