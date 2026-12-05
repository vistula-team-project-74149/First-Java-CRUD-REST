
package com.example.customerapp;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository repository;

    public CustomerController(CustomerRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Customer> getAllCustomers(
            @RequestParam(required = false) String name) {

        if (name != null && !name.isBlank()) {
            return repository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
                    name, name);
        }

        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomer(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Customer> createCustomer(
            @RequestBody Customer customer) {

        if (!isValid(customer)) {
            return ResponseEntity.badRequest().build();
        }

        Customer newCustomer = new Customer(
                customer.getFirstName().trim(),
                customer.getLastName().trim());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(repository.save(newCustomer));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(
            @PathVariable Long id,
            @RequestBody Customer customer) {

        if (!isValid(customer)) {
            return ResponseEntity.badRequest().build();
        }

        return repository.findById(id)
                .map(existing -> {
                    existing.setFirstName(customer.getFirstName().trim());
                    existing.setLastName(customer.getLastName().trim());
                    return ResponseEntity.ok(repository.save(existing));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private boolean isValid(Customer customer) {
        return customer.getFirstName() != null
                && !customer.getFirstName().isBlank()
                && customer.getLastName() != null
                && !customer.getLastName().isBlank();
    }
}
