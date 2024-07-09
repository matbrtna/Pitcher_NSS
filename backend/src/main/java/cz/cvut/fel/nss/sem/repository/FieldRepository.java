package cz.cvut.fel.nss.sem.repository;

import cz.cvut.fel.nss.sem.entities.Fields.Field;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FieldRepository extends JpaRepository<Field, UUID> {
        <S extends Field> S save(S entity);

        <S extends Field> Iterable<S> saveAll(Iterable<S> entities);

        Optional<Field> findById(UUID id);

        boolean existsById(UUID id);

        Iterable<Field> findAll();

        Iterable<Field> findAllById(Iterable<UUID> ids);

        long count();

        void deleteById(ID id);

        void delete(T entity);

        void deleteAllById(Iterable<? extends UUID> ids);

        void deleteAll(Iterable<? extends Field> entities);

        void deleteAll();
}
