package pl.wsb.plon.garden.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.plon.garden.entity.AllotmentGarden;

/**
 * Repozytorium ogrodów działkowych: gotowe findAll, findById, save, delete z JpaRepository.
 */
public interface AllotmentGardenRepository extends JpaRepository<AllotmentGarden, Long> {
}
