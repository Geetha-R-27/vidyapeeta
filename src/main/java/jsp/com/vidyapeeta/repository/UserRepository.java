package jsp.com.vidyapeeta.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.com.vidyapeeta.entity.User;



public interface UserRepository extends JpaRepository<User,Long>{

    boolean existsByEmail(String email);

    boolean existsByMobile(Long mobile);

    User findByMobile(Long mobile);

    User findByEmail(String email);

}
