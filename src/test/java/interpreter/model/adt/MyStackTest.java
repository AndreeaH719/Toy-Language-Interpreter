package interpreter.model.adt;

import interpreter.exceptions.ADTException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MyStackTest {

    private MyStack<Integer> stack;

    @BeforeEach
    void setUp(){
        stack = new MyStack<>();
    }

    @Test
    void lifo_order() throws ADTException{
        stack.push(81);
        stack.push(18);
        stack.push(9);

        assertEquals(9, stack.pop());
        assertEquals(18, stack.pop());
        assertEquals(81, stack.pop());
    }

    @Test
    void empty_pop()
    {
        assertThrows(ADTException.class, () -> stack.pop());
    }

    @Test
    void toListTest()
    {
        stack.push(8);
        stack.push(1);
        stack.push(9);
        assertEquals(List.of(9,1,8), stack.toList());
    }
}
