package interpreter.model.adt;

import interpreter.exceptions.OutOfBoundsException;

import java.util.ArrayList;

public interface IList<T> {
    void add(T elem);
    T get(int p)  throws OutOfBoundsException;
    int size();
}
