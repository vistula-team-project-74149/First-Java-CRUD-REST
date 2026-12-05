
package com.example.customerapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class StatisticsController {

    private final CustomerRepository repository;

    public StatisticsController(CustomerRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/api/customers/statistics")
    public Map<String, Object> getStatistics() {
        return Map.of(
                "totalCustomers", repository.count(),
                "contributorStudentId", "73841"
        );
    }
}
