package pl.wsb.plon.gardener.dto;

import pl.wsb.plon.gardener.entity.Gardener;

/**
 * LAB 05: DTO odpowiedzi, czyli to, co klient API widzi o działkowcu.
 * Zamiast całych encji powiązanych (konto, ogród, uprawy) tylko nazwa ogrodu.
 * Jackson zamienia gettery na pola JSON (getFullName() → "fullName").
 */
public class GardenerResponseDTO {

    private final Long id;
    private final String fullName;
    private final String phone;
    private final String plotNumber;
    private final Integer plotAreaM2;
    private final String gardenName;

    public GardenerResponseDTO(Long id, String fullName, String phone, String plotNumber,
                               Integer plotAreaM2, String gardenName) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.plotNumber = plotNumber;
        this.plotAreaM2 = plotAreaM2;
        this.gardenName = gardenName;
    }

    // mapowanie encja → DTO w jednym miejscu; wołane w serwisie (w transakcji, więc garden da się doczytać)
    public static GardenerResponseDTO from(Gardener g) {
        return new GardenerResponseDTO(g.getId(), g.getFullName(), g.getPhone(),
                g.getPlotNumber(), g.getPlotAreaM2(), g.getGarden().getName());
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public String getPlotNumber() {
        return plotNumber;
    }

    public Integer getPlotAreaM2() {
        return plotAreaM2;
    }

    public String getGardenName() {
        return gardenName;
    }
}
