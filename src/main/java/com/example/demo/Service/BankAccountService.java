
package com.example.demo.Service;

import com.example.demo.DAO.BankAccountDAO;
import com.example.demo.Entity.BankAccount;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BankAccountService {

    private final BankAccountDAO dao;

    public BankAccountService(BankAccountDAO dao) {
        this.dao = dao;
    }

    public BankAccount create(BankAccount account) {
        return dao.save(account);
    }

    public List<BankAccount> getAll() {
        return dao.findAll();
    }

    public BankAccount getById(Long id) {
        return dao.findById(id);
    }

    public BankAccount update(Long id, BankAccount account) {
        return dao.update(id, account);
    }

    public void delete(Long id) {
        dao.delete(id);
    }
}
