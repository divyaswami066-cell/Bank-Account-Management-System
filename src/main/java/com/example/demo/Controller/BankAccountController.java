
package com.example.demo.Controller;

import com.example.demo.Entity.BankAccount;
import com.example.demo.Service.BankAccountService;


import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
@CrossOrigin(origins = {
    "http://127.0.0.1:5500",
    "http://localhost:5500"
})
@RestController
@RequestMapping("/api/accounts")
public class BankAccountController {

    private final BankAccountService service;

    public BankAccountController(BankAccountService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<BankAccount> create(
            @RequestBody BankAccount account) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(account));
    }

    @GetMapping
    public List<BankAccount> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public BankAccount getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public BankAccount update(
            @PathVariable Long id,
            @RequestBody BankAccount account) {
        return service.update(id, account);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
