package fa25.SE190573.repository;

import fa25.SE190573.entity.computers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface computersRepository extends JpaRepository<computers, Integer> {
}
