package org.sawaklaudia.repositories;

import org.sawaklaudia.entities.ProductsInTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductsInTransactionRepository extends JpaRepository<ProductsInTransaction, Long> {
}
