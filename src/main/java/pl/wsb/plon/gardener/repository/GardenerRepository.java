package pl.wsb.plon.gardener.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.plon.gardener.entity.Gardener;
import pl.wsb.plon.offer.entity.OfferStatus;

import java.util.List;

/**
 * Repozytorium działkowców: gotowe findAll, findById, save, delete z JpaRepository
 * oraz zapytania JPQL dla pytań inwestora (LAB 04).
 */
public interface GardenerRepository extends JpaRepository<Gardener, Long> {

    // LAB 05: czy konto ma już działkowca? (@OneToOne: jedno konto = jeden działkowiec); reguła przy dodawaniu (409)
    boolean existsByAccount_Id(Long accountId);

    // LAB 04 · P2: działkowcy, którzy mają co najmniej jedną ofertę o podanym statusie; każdy raz (distinct).
    // Warunek dotyczy ofert (druga strona relacji Offer.gardener), więc join od Offer do Gardener.
    @Query("""
            select distinct g
            from Offer o join o.gardener g
            where o.status = :status
            """)
    List<Gardener> gardenersWithOfferStatus(@Param("status") OfferStatus status);

    // LAB 04 · P3: zestawienie dla każdego ogrodu: nazwa, liczba działkowców, łączna powierzchnia działek (m²);
    // od największej liczby działkowców, przy remisie alfabetycznie. Wynik to projekcja GardenStats, nie encja.
    @Query("""
            select a.name as gardenName, count(g) as gardeners, sum(g.plotAreaM2) as totalAreaM2
            from Gardener g join g.garden a
            group by a.name
            order by count(g) desc, a.name asc
            """)
    List<GardenStats> gardenStats();
}
