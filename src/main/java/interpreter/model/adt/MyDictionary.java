package interpreter.model.adt;

import java.util.HashMap;
import java.util.Map;

import interpreter.exceptions.ADTException;

public class MyDictionary<K, V> implements IDictionary<K,V>{
    private final HashMap<K, V> dictionary =new HashMap<>();

    @Override
    public boolean isDefined(K key)
    {
       return dictionary.containsKey(key);
    }

    @Override
    public V lookup(K key) throws ADTException
    {
        if(!dictionary.containsKey((key)))
            throw new ADTException("Key not defined.");
        return dictionary.get(key);
    }

    @Override
    public void put(K key, V value)
    {
        dictionary.put(key, value);
    }

    @Override
    public void update(K key, V value) throws ADTException
    {
        if(!dictionary.containsKey(key))
            throw new ADTException("Key not defined.");
        dictionary.replace(key, value);
    }

    @Override
    public void remove(K key) throws ADTException
    {
        if(!dictionary.containsKey(key))
            throw new ADTException("Key not defined.");
        dictionary.remove(key);

    }

    public Map<K, V> toMap()
    {
        return Map.copyOf(dictionary);
    }

    @Override
    public IDictionary<K,V> copy()
    {
         MyDictionary<K,V> copyDictionary = new MyDictionary<>();
         for(Map.Entry<K,V> entry:dictionary.entrySet())
         {
             copyDictionary.put(entry.getKey(), entry.getValue());
         }
         return copyDictionary;
    }

    @Override
    public String toString()
    {
        return dictionary.toString();
    }

}
