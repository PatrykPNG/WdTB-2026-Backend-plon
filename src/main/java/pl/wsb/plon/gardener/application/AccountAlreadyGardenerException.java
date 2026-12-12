package pl.wsb.plon.gardener.application;

/**
 * LAB 05: reguła biznesowa „jedno konto = jeden działkowiec” złamana; ApiErrors zamienia na 409.
 */
public class AccountAlreadyGardenerException extends RuntimeException {

    public AccountAlreadyGardenerException(Long accountId) {
        super("Konto o id " + accountId + " ma już działkowca");
    }
}
