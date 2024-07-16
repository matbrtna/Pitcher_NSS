package cz.cvut.fel.nss.sem.pipes;

import cz.cvut.fel.nss.sem.filters.Filter;

import java.util.ArrayList;
import java.util.List;

public class Pipe<T> {
    private final List<Filter<T>> filters;

    public Pipe(List<Filter<T>> filters) {
        this.filters = filters;
    }
}
