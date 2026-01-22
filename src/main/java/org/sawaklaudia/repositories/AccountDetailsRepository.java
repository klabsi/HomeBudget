package org.sawaklaudia.repositories;

import org.sawaklaudia.entities.AccountDetails;
import org.sawaklaudia.springsecurity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountDetailsRepository extends JpaRepository<AccountDetails, Long> {

    AccountDetails findByRole(Role role);
}
