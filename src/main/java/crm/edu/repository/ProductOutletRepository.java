package crm.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import crm.edu.model.ProductOutlet;

@Repository
public interface ProductOutletRepository extends JpaRepository<ProductOutlet, Long>{

}
