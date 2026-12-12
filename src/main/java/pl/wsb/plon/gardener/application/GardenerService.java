package pl.wsb.plon.gardener.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.plon.account.domain.UserAccount;
import pl.wsb.plon.account.repository.UserAccountRepository;
import pl.wsb.plon.garden.entity.AllotmentGarden;
import pl.wsb.plon.garden.repository.AllotmentGardenRepository;
import pl.wsb.plon.gardener.dto.GardenReportDTO;
import pl.wsb.plon.gardener.dto.GardenerResponseDTO;
import pl.wsb.plon.gardener.dto.NewGardenerRequestDTO;
import pl.wsb.plon.gardener.entity.Gardener;
import pl.wsb.plon.gardener.repository.GardenerRepository;

import java.util.List;

/**
 * LAB 05: serwis działkowców („kucharz”): decyzje, reguły, zapis i mapowanie encji na DTO.
 * Nie wie nic o HTTP; poza serwis wychodzą tylko DTO, nigdy encje.
 */
@Service
// domyślnie metody tylko czytają z bazy; metoda zapisująca dostaje własne @Transactional
@Transactional(readOnly = true)
public class GardenerService {

    // zależności: repozytoria; final, bo się nie zmieniają
    private final GardenerRepository gardeners;
    private final UserAccountRepository accounts;
    private final AllotmentGardenRepository gardens;

    // Spring przy starcie wstrzyknie tu gotowe repozytoria (bez @Autowired na polach)
    public GardenerService(GardenerRepository gardeners, UserAccountRepository accounts,
                           AllotmentGardenRepository gardens) {
        this.gardeners = gardeners;
        this.accounts = accounts;
        this.gardens = gardens;
    }

    // GET /api/gardeners: wszyscy działkowcy; encje z bazy → DTO
    public List<GardenerResponseDTO> all() {
        return gardeners.findAll().stream().map(GardenerResponseDTO::from).toList();
    }

    // GET /api/gardeners/{id}: jeden działkowiec; brak → NotFoundException → 404 (ApiErrors.notFound)
    public GardenerResponseDTO byId(Long id) {
        Gardener gardener = gardeners.findById(id)
                .orElseThrow(() -> new NotFoundException("Działkowiec", id));
        return GardenerResponseDTO.from(gardener);
    }

    // GET /api/gardeners/report: pytanie P3 (zapytanie GROUP BY z LAB 04) → wiersze raportu jako DTO
    public List<GardenReportDTO> report() {
        return gardeners.gardenStats().stream().map(GardenReportDTO::from).toList();
    }

    // POST /api/gardeners: DTO żądania → sprawdzenie reguł → encja → zapis → DTO odpowiedzi
    @Transactional
    public GardenerResponseDTO add(NewGardenerRequestDTO request) {
        // brak konta → 404
        UserAccount account = accounts.findById(request.getAccountId())
                .orElseThrow(() -> new NotFoundException("Konto", request.getAccountId()));
        // reguła biznesowa: jedno konto = jeden działkowiec → 409
        if (gardeners.existsByAccount_Id(account.getId())) {
            throw new AccountAlreadyGardenerException(account.getId());
        }
        // brak ogrodu → 404
        AllotmentGarden garden = gardens.findById(request.getGardenId())
                .orElseThrow(() -> new NotFoundException("Ogród", request.getGardenId()));

        Gardener saved = gardeners.save(new Gardener(request.getFullName(), request.getPhone(),
                request.getPlotNumber(), request.getPlotAreaM2(), account, garden));
        return GardenerResponseDTO.from(saved);
    }
}
