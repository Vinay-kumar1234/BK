package net.javavk.Banking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import net.javavk.Banking.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
}
