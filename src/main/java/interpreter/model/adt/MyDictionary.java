package interpreter.model.adt;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;

public class MyDictionary<K, V> implements IDictionary<K,V>{
    private final HashMap<K, V> dictionary =new HashMap<>();
    @Override
    public boolean isDefined(K key)
    {
       return dictionary.containsKey(key);
    }
    @Override
    public V lookup(K key)
    {
        return dictionary.get(key);
    }
    @Override
    public void put(K key, V value)
    {
        dictionary.put(key, value);
    }
    @Override
    public void update(K key, V value)
    {
        for(K i: dictionary.keySet())
        {
            if(i == key)
            {
                dictionary.replace(i, value);
            }

        }
    }

}
