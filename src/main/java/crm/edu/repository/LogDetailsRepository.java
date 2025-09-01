package crm.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import crm.edu.model.LogDetails;
import crm.edu.model.User;


@Repository
public interface LogDetailsRepository extends JpaRepository<LogDetails, Integer>{

	LogDetails findTopByUserOrderByInTimeDesc(User user);

}
