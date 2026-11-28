package pl.wsb.plon.reservation.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.plon.reservation.entity.Reservation;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * LAB 04 · P1: zapytanie pochodne przez relację Reservation.offer.
 * Baza H2 z data.sql + dodatkowa rezerwacja z sql/p1.sql.
 */
@DataJpaTest
class P1ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservations;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Jakie rezerwacje dotyczą ofert podanej uprawy? Od najwcześniejszej daty odbioru.")
    void p1ReservationsOfCrop() {
        List<Reservation> found = reservations.findByOffer_CropNameOrderByPickupDateAsc("Pomidory malinowe");

        // data.sql: 14.08 (Sąsiad), p1.sql: 13.08 (Kuba); wcześniejsza data musi być pierwsza
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Reservation::getPickupDate)
                .containsExactly(LocalDate.of(2026, 8, 13), LocalDate.of(2026, 8, 14));
    }
}
