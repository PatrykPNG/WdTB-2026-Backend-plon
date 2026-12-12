package pl.wsb.plon.gardener.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.plon.gardener.repository.GardenerRepository;

/**
 * LAB 05: serwis działkowców („kucharz”): decyzje, reguły, zapis i mapowanie encji na DTO.
 * Nie wie nic o HTTP; poza serwis wychodzą tylko DTO, nigdy encje.
 */
@Service
// domyślnie metody tylko czytają z bazy; metoda zapisująca dostaje własne @Transactional
@Transactional(readOnly = true)
public class GardenerService {

    // zależność: repozytorium z LAB 04; final, bo się nie zmienia
    private final GardenerRepository gardeners;

    // Spring przy starcie wstrzyknie tu gotowe repozytorium (bez @Autowired na polu)
    public GardenerService(GardenerRepository gardeners) {
        this.gardeners = gardeners;
    }
}
