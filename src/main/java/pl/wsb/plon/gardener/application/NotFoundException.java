package pl.wsb.plon.gardener.application;

/**
 * LAB 05: wspólny wyjątek „nie ma takiego elementu”; rzuca go serwis, ApiErrors zamienia go na 404.
 * Przykłady: new NotFoundException("Konto", 9), new NotFoundException("Działkowiec", id).
 */
public class NotFoundException extends RuntimeException {

    public NotFoundException(String what, Long id) {
        super(what + " o id " + id + " nie istnieje");
    }
}
