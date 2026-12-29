package Retail;


import java.util.*;


import java.util.*;

public class Repository<T extends RepositoryItem> {
    private List<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public List<T> getAll() {
        return items;
    }
}

