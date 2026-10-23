package interpreter.model.adt;

import interpreter.exceptions.ADTException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
}
