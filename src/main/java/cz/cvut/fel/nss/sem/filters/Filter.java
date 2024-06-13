package cz.cvut.fel.nss.sem.filters;

import cz.cvut.fel.nss.sem.reservation.*;

public interface Filter<T>{

    /**
     * Method to apply a filter on the given entity.
     *
     * @param entity The entity (e.g., Reservation, Payment, User) to apply the filter to.
     * @return true if the entity meets the filter criteria; false otherwise
     */
    boolean applyFilter(T entity);

}