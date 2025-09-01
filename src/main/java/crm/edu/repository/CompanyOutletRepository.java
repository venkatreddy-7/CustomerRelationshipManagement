package crm.edu.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import crm.edu.model.CompanyOutlet;

@Repository
public interface CompanyOutletRepository extends JpaRepository<CompanyOutlet, Integer>{


	List<CompanyOutlet> findByOutletCategoryIgnoreCase(String outletCategory);

	

}
