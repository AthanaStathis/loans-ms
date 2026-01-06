package com.athanasios.loans.auditor;

import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component("auditorAwareImpl")
public class AuditorAwareImpl implements AuditorAware<String> {

        @Override
        public Optional<String> getCurrentAuditor() {
            System.out.println("======= AuditorAware called!");
            return Optional.of("Loans Microservice Auditor");
        }
}
