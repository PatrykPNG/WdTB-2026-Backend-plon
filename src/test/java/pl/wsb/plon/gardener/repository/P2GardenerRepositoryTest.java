package pl.wsb.plon.gardener.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.plon.gardener.entity.Gardener;
import pl.wsb.plon.offer.entity.OfferStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * LAB 04 · P2: @Query w JPQL z JOIN (Offer → Gardener).
 * Baza H2 z data.sql + dodatkowe oferty z sql/p2.sql.
 */
@DataJpaTest
class P2GardenerRepositoryTest {

    @Autowired
    private GardenerRepository gardeners;

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Którzy działkowcy mają co najmniej jedną ofertę o podanym statusie? Każdy działkowiec tylko raz.")
    void p2GardenersWithAvailableOffer() {
        List<Gardener> found = gardeners.gardenersWithOfferStatus(OfferStatus.AVAILABLE);

        // Ola ma 2 oferty AVAILABLE, ale jest raz; Marcin (RESERVED) nie pasuje
        assertThat(found).extracting(Gardener::getFullName)
                .containsExactlyInAnyOrder("Ola Zielińska", "Patryk Ostrowski");
    }
}
