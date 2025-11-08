package fa25.SE190573.repository;

import fa25.SE190573.entity.users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

@Repository
public interface usersRepository extends JpaRepository<users, Integer> {
    users findByEmailAndPassword(String email, String password);
}
