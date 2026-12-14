
package com.example.demo.Repository;

import com.example.demo.Entity.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepository
        extends JpaRepository<BankAccount, Long> {

    boolean existsByAccountNumber(String accountNumber);

    boolean existsByAccountNumberAndAccountIdNot(
            String accountNumber, Long accountId);
}
