package pl.wsb.plon.gardener.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

/**
 * LAB 04 · P3: zestawienie GROUP BY zwracające projekcję GardenStats.
 * Baza H2 z data.sql + dodatkowy działkowiec z sql/p3.sql.
 */
@DataJpaTest
class P3GardenerRepositoryTest {

    @Autowired
    private GardenerRepository gardeners;

    @Test
    @Sql("/sql/p3.sql")
    @DisplayName("P3 Ilu działkowców skupia każdy ogród działkowy? Nazwa ogrodu, liczba działkowców, łączna powierzchnia działek w m², od największej liczby działkowców.")
    void p3GardenStats() {
        List<GardenStats> stats = gardeners.gardenStats();

        // Malwa: Patryk 300 + Kuba 200; pozostałe po jednym działkowcu, przy remisie alfabetycznie
        assertThat(stats)
                .extracting(GardenStats::getGardenName, GardenStats::getGardeners, GardenStats::getTotalAreaM2)
                .containsExactly(
                        tuple("ROD Malwa", 2L, 500L),
                        tuple("ROD Pod Dębami", 1L, 400L),
                        tuple("ROD Słonecznik", 1L, 250L));
    }
}
