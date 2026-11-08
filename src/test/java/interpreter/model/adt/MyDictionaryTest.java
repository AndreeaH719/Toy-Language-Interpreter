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
}


