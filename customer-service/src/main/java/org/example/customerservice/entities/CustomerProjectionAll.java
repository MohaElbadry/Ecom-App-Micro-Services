package org.example.customerservice.entities;

import org.springframework.data.rest.core.config.Projection;

@Projection(name = "All",types = Customer.class)
public interface CustomerProjectionAll {
    Long getId();
    String getName();
    String getEmail();
}
