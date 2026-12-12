package pl.wsb.plon.gardener.dto;

import pl.wsb.plon.gardener.repository.GardenStats;

/**
 * LAB 05 · P3: jeden wiersz raportu „ogród → liczba działkowców, łączna powierzchnia działek (m²)”.
 * Projekcja GardenStats (interfejs z repozytorium) nie wychodzi do API; klient dostaje to DTO.
 */
public class GardenReportDTO {

    private final String gardenName;
    private final long gardeners;
    private final Long totalAreaM2;

    public GardenReportDTO(String gardenName, long gardeners, Long totalAreaM2) {
        this.gardenName = gardenName;
        this.gardeners = gardeners;
        this.totalAreaM2 = totalAreaM2;
    }

    // mapowanie projekcja → DTO w jednym miejscu; wołane w serwisie
    public static GardenReportDTO from(GardenStats s) {
        return new GardenReportDTO(s.getGardenName(), s.getGardeners(), s.getTotalAreaM2());
    }

    public String getGardenName() {
        return gardenName;
    }

    // count(g) zawsze daje liczbę, więc long
    public long getGardeners() {
        return gardeners;
    }

    // sum(...) zwraca Long (w teorii może być null)
    public Long getTotalAreaM2() {
        return totalAreaM2;
    }
}
