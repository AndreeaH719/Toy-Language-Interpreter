package interpreter.model.adt;

import interpreter.exceptions.ADTException;

import java.util.ArrayList;
import java.util.List;

public class MyList<T> implements IList<T>{
    private final ArrayList<T> list = new ArrayList<>();

    @Override
    public void add(T element)
    {
        list.add(element);
    }

    @Override
    public T get(int p) throws ADTException
    {
        if(p >= list.size() || p < 0)
            throw new ADTException("the positon is invalid");
        return list.get(p);
    }

    @Override
    public int size()
    {
        return list.size();
    }

    @Override
    public List<T> toList()
    {
        return List.copyOf(list);
    }

    @Override
    public String toString()
    {
        return list.toString();
    }
}

