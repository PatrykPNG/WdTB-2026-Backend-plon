package pl.wsb.plon.gardener.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.plon.gardener.application.GardenerService;
import pl.wsb.plon.gardener.dto.GardenReportDTO;
import pl.wsb.plon.gardener.dto.GardenerResponseDTO;
import pl.wsb.plon.gardener.dto.NewGardenerRequestDTO;

import java.net.URI;
import java.util.List;

/**
 * LAB 05: kontroler działkowców („kelner”): przyjmuje żądanie HTTP, woła jedną metodę serwisu i oddaje JSON.
 * Nie podejmuje decyzji, nie używa repozytorium, nie przyjmuje ani nie zwraca encji (tylko DTO).
 */
// wynik metod zamieniany na JSON
@RestController
// wspólny początek adresów wszystkich metod tej klasy
@RequestMapping("/api/gardeners")
public class GardenerController {

    // zależność: serwis, a nie repozytorium
    private final GardenerService service;

    // Spring przy starcie wstrzyknie tu gotowy serwis
    public GardenerController(GardenerService service) {
        this.service = service;
    }

    // GET /api/gardeners: lista działkowców (200)
    @GetMapping
    public List<GardenerResponseDTO> all() {
        return service.all();
    }

    // GET /api/gardeners/report: raport P3, ile działkowców i m² w każdym ogrodzie (200)
    // stały adres /report Spring dopasowuje przed wzorcem /{id}
    @GetMapping("/report")
    public List<GardenReportDTO> report() {
        return service.report();
    }

    // GET /api/gardeners/1: jeden działkowiec (200); brak → 404 z ApiErrors
    @GetMapping("/{id}")
    public GardenerResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    // POST /api/gardeners: nowy działkowiec; @Valid sprawdza DTO (złe dane → 400), sukces → 201 + nagłówek Location
    @PostMapping
    public ResponseEntity<GardenerResponseDTO> add(@Valid @RequestBody NewGardenerRequestDTO request) {
        GardenerResponseDTO saved = service.add(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }
}
