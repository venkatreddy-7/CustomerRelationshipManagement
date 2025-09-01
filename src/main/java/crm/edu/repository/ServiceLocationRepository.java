package crm.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import crm.edu.model.ServiceLocation;

@Repository
public interface ServiceLocationRepository extends JpaRepository<ServiceLocation, Integer>{

}
