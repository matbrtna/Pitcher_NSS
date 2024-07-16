package cz.cvut.fel.nss.sem.repository;

import cz.cvut.fel.nss.sem.entities.users.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
//        @Query("SELECT p FROM Player p WHERE p.user_id= :user_id")
//        User findByPlayerId(@Param("user_id") Long user_id);
//
//        @Query("SELECT o FROM Owner o WHERE o.user_id= :user_id")
//        User findByOwnerId(@Param("user_id") Long user_id);
//
//        @Query("SELECT a FROM Admin a WHERE a.user_id= :user_id")
//        User findByAdminId(@Param("user_id") Long user_id);



}
