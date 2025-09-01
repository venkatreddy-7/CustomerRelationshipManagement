package crm.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import crm.edu.model.ProductPricing;

@Repository
public interface ProductPricingRepository extends JpaRepository<ProductPricing, Long>{

}
