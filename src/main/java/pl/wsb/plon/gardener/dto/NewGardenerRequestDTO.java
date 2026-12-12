package pl.wsb.plon.gardener.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * LAB 05: DTO żądania POST /api/gardeners, czyli dane nowego działkowca od klienta.
 * Bez id (nadaje je baza). Adnotacje walidacji sprawdza @Valid w kontrolerze: złe dane → 400.
 * Jackson potrzebuje konstruktora bez argumentów (domyślny) i setterów.
 */
public class NewGardenerRequestDTO {

    @NotBlank
    @Size(max = 100)
    private String fullName;

    // opcjonalny
    @Size(max = 20)
    private String phone;

    @NotBlank
    @Size(max = 10)
    private String plotNumber;

    // opcjonalna, ale jeśli podana, to dodatnia
    @Positive
    private Integer plotAreaM2;

    // konto użytkownika, które staje się działkowcem
    @NotNull
    private Long accountId;

    // ogród działkowy, w którym jest działka
    @NotNull
    private Long gardenId;

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPlotNumber() {
        return plotNumber;
    }

    public void setPlotNumber(String plotNumber) {
        this.plotNumber = plotNumber;
    }

    public Integer getPlotAreaM2() {
        return plotAreaM2;
    }

    public void setPlotAreaM2(Integer plotAreaM2) {
        this.plotAreaM2 = plotAreaM2;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public Long getGardenId() {
        return gardenId;
    }

    public void setGardenId(Long gardenId) {
        this.gardenId = gardenId;
    }
}
