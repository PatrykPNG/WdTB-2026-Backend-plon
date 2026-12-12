package pl.wsb.plon.gardener.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.plon.gardener.application.AccountAlreadyGardenerException;
import pl.wsb.plon.gardener.application.NotFoundException;

/**
 * LAB 05: wspólna obsługa błędów wszystkich kontrolerów.
 * Serwis rzuca wyjątek (nie wie nic o HTTP), a tu zamieniamy go na odpowiedź ProblemDetail
 * (JSON z polami status, title, detail) z właściwym kodem.
 */
@RestControllerAdvice
public class ApiErrors {

    // brak elementu (konto, ogród, działkowiec…) → 404
    @ExceptionHandler(NotFoundException.class)
    public ProblemDetail notFound(NotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    // reguła biznesowa złamana: konto ma już działkowca → 409
    @ExceptionHandler(AccountAlreadyGardenerException.class)
    public ProblemDetail accountAlreadyGardener(AccountAlreadyGardenerException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }
}
