package interpreter.model.adt;

import interpreter.exceptions.ADTException;

import java.util.ArrayList;
import java.util.List;

public class MyList<T> implements IList<T>{
    private final ArrayList<T> list = new ArrayList<>();

    @Override
    public synchronized void add(T element)
    {
        list.add(element);
    }

    @Override
    public synchronized T get(int p) throws ADTException
    {
        if(p >= list.size() || p < 0)
            throw new ADTException("the positon is invalid");
        return list.get(p);
    }

    @Override
    public synchronized int size()
    {
        return list.size();
    }

    @Override
    public synchronized List<T> toList()
    {
        return List.copyOf(list);
    }

    @Override
    public synchronized String toString()
    {
        return list.toString();
    }
}

