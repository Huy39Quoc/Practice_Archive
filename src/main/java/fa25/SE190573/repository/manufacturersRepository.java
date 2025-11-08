package fa25.SE190573.repository;

import fa25.SE190573.entity.manufacturers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface manufacturersRepository extends JpaRepository<manufacturers, Integer> {
}
