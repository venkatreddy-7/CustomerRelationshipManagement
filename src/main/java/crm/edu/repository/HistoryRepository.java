package crm.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import crm.edu.model.History;

@Repository
public interface HistoryRepository extends JpaRepository<History, Long>{

}
