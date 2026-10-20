package interpreter.model.adt;

import interpreter.exceptions.OutOfBoundsException;

import java.util.ArrayList;

public class MyList<T> implements IList<T>{
    private final ArrayList<T> list = new ArrayList<>();
    @Override
    public void add(T element)
    {
        list.add(element);
    }
    @Override
    public T get(int p) throws OutOfBoundsException
    {
        if(p > list.size() || p < 0)
            throw new OutOfBoundsException("the positon is invalid");
        return list.get(p);
    }
    @Override
    public int size()
    {
        return list.size();
    }
}

