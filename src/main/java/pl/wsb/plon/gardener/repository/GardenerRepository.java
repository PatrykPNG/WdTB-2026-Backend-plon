package pl.wsb.plon.gardener.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.plon.gardener.entity.Gardener;

/**
 * Repozytorium działkowców: gotowe findAll, findById, save, delete z JpaRepository.
 */
public interface GardenerRepository extends JpaRepository<Gardener, Long> {
}
