package crm.edu.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import crm.edu.controller.RoleController;
import crm.edu.model.CustomerPurchase;



@Repository
public interface CustomerPurchaseRepository extends JpaRepository<CustomerPurchase, String>{

//	Optional<CustomerPurchase> findTopByOrderByPurchaseCodeDesc();
//
//	List<CustomerPurchase> findByUserUserId(Long userId);
	
	//Optional<CustomerPurchase> findTopByOrderByPurchaseCodeDesc();

    // Find all purchases by User ID
    List<CustomerPurchase> findByUserUserId(Long userId);
	

//	List<CustomerPurchase> findByUserUserId(Long userId);

}
