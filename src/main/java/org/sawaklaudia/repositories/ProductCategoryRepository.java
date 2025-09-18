package org.sawaklaudia.repositories;

import org.sawaklaudia.entities.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductCategoryRepository extends JpaRepository<ProductCategory, Long> {

    @Query(
            nativeQuery = true, value = "SELECT * FROM product_category "
            + "WHERE category_name = :categoryName"
    )
    ProductCategory findCategoryByName(@Param("categoryName") String categoryName);
}
