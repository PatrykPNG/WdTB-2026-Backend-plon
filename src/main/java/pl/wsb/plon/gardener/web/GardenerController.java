package pl.wsb.plon.gardener.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.plon.gardener.application.GardenerService;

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
}
