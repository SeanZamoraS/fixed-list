package com.pluralsight;

import java.util.List;

public class FixedList<T>
{
    private List<T> items;
    private int maxSize;

    FixedList(int maxSize)
    {
        this.maxSize = maxSize;
    }

    public void add(T item)
    {
        if (items.size() < maxSize)
        {
            items.add(item);
        }
        else
        {
            throw new RuntimeException("Fixed list is full and cannot be added to.");
        }
    }

    public List<T> getItems()
    {
        return items;
    }


}
