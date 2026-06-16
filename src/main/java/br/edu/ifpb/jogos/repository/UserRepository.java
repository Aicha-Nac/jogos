package br.edu.ifpb.jogos.repository;

import br.edu.ifpb.jogos.model.User;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    @Query("SELECT u FROM User u WHERE TRIM(u.username) = TRIM(:username)")
    Optional<User> findByUsername(@Param("username") String username);
}