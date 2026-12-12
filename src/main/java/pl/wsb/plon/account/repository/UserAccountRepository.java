package pl.wsb.plon.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.plon.account.domain.UserAccount;

/**
 * LAB 05: repozytorium kont; serwis działkowców szuka tu konta przy dodawaniu działkowca.
 */
public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
}
