package crm.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import crm.edu.model.Warranty;

@Repository
public interface WarrantyRepository extends JpaRepository<Warranty, Integer>{

}
