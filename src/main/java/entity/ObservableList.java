package entity;

import java.util.ArrayList;
import java.util.List;

public class ObservableList<T> {
    private final List<T> list = new ArrayList<>();
    private final List<Runnable> listeners = new ArrayList<>();

    public void addListener(Runnable listener) {
        listeners.add(listener);
    }

    private void fireChanged() {
        for (Runnable r : listeners) {
            r.run();
        }
    }

    public void add(T item) {
        list.add(item);
        fireChanged();
    }

    public void remove(int index) {
        list.remove(index);
        fireChanged();
    }

    public T get(int index) {
        return list.get(index);
    }

    public int size() {
        return list.size();
    }

    public List<T> getList() {
        return list;
    }
}