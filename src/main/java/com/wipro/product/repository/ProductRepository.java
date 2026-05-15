package com.wipro.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.wipro.product.entity.Product;
@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
/*public Employee findByFirstName(String firstName);
@Query("SELECT e FROM Employee e WHERE e.firstName = :firstName1")
Employee findByEmployeeFirstName(@Param("firstName1") String firstName);

Employee findByFirstNameAndLastName(String firstName, String lastName);
@Query("SELECT e FROM Employee e WHERE e.firstName = :firstName1 AND e.lastName = :lastName1")
	Employee findByEmployeeFirstNameAndLastName (@Param("firstName1") String firstName, @Param("lastName1") String lastName);
*/
}
