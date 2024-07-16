package cz.cvut.fel.nss.sem.repository;

import cz.cvut.fel.nss.sem.entities.Fields.SportCenter;
import cz.cvut.fel.nss.sem.entities.users.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface SportCenterRepository extends JpaRepository<SportCenter, Long> {
    @Query("SELECT sc FROM SportCenter sc WHERE sc.sport_center_id= :id")
    SportCenter findBySportCenterId(@Param("id") Long id);
}
