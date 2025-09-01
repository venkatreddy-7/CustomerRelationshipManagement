
package crm.edu.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import crm.edu.model.Role;
import crm.edu.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{

	
//	@Query("SELECT u FROM User u where u.mobileNo=:mobileNo AND u.password=:password")
//	User postByMobileandPassword(@Param("mobileNo") String mobileNo,@Param("password") String password);
	@Query("SELECT u FROM User u where u.mobileNo=:mobileNo AND u.password=:password")
	User findByMobileNoAndPassword(@Param("mobileNo") String mobileNo,@Param("password") String password);
	
	@Query("SELECT u FROM User u where u.emailId=:emailId AND u.password=:password")
	User findByEmailIdAndPassword(@Param("emailId") String emailId,@Param("password") String password);

	boolean existsByEmailId(String emailId);

	boolean existsByMobileNo(String mobileNo);
	Optional<User> findByEmailId(String emailId);

	Optional<User> findByMobileNo(String mobileNo);

	

}