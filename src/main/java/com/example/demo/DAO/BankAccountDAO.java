
package com.example.demo.DAO;

import com.example.demo.Entity.BankAccount;
import com.example.demo.Repository.BankAccountRepository;

import org.springframework.stereotype.Component;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Component
public class BankAccountDAO {

    private final BankAccountRepository repo;

    public BankAccountDAO(BankAccountRepository repo) {
        this.repo = repo;
    }

    public BankAccount save(BankAccount account) {
        if (repo.existsByAccountNumber(account.getAccountNumber())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Account number already exists");
        }

        account.setAccountId(null);
        return repo.save(account);
    }

    public List<BankAccount> findAll() {
        return repo.findAll();
    }

    public BankAccount findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account not found"));
    }

    public BankAccount update(Long id, BankAccount account) {
        BankAccount old = findById(id);

        if (repo.existsByAccountNumberAndAccountIdNot(
                account.getAccountNumber(), id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Account number already exists");
        }

        old.setAccountHolderName(account.getAccountHolderName());
        old.setAccountNumber(account.getAccountNumber());
        old.setAccountType(account.getAccountType());
        old.setBranchName(account.getBranchName());
        old.setBalance(account.getBalance());
        old.setOpeningDate(account.getOpeningDate());

        return repo.save(old);
    }

    public void delete(Long id) {
        repo.delete(findById(id));
    }
}
