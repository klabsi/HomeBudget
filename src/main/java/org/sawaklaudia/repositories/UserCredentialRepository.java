package org.sawaklaudia.repositories;

import org.sawaklaudia.entities.UserCredential;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserCredentialRepository extends JpaRepository<UserCredential, Long> {

    @Query(nativeQuery = true, value = "Select user_credential_id from UserCredential where username = :username")
    UserCredential findByUsername(@Param("username") String username);
}
