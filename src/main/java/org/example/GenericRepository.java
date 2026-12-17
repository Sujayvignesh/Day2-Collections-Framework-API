
package org.example;

import java.util.*;

public class GenericRepository<T extends Comparable<T>> {

    private Map<Integer, T> dataMap = new HashMap<>();
    private Set<T> dataSet = new HashSet<>();
    private List<T> sortedList = new ArrayList<>();

    public void add(int id, T item) {

        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }

        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive.");
        }

        if (dataMap.containsKey(id)) {
            throw new IllegalArgumentException("ID already exists.");
        }

        if (!dataSet.add(item)) {
            throw new IllegalArgumentException("Duplicate item is not allowed.");
        }

        dataMap.put(id, item);
        sortedList.add(item);
        Collections.sort(sortedList);

        System.out.println("Item added successfully.");
    }

    public T findById(int id) {
        if (!dataMap.containsKey(id)) {
            throw new IllegalArgumentException("Item not found.");
        }

        return dataMap.get(id);
    }

    public void displayAll() {
        if (sortedList.isEmpty()) {
            System.out.println("No records available.");
            return;
        }

        System.out.println("\nEmployees sorted by name:");

        for (T item : sortedList) {
            System.out.println(item);
        }
    }

    public void displayUniqueItems() {
        System.out.println("\nUnique employee records:");

        for (T item : dataSet) {
            System.out.println(item);
        }
    }

    public int size() {
        return dataMap.size();
    }
}
