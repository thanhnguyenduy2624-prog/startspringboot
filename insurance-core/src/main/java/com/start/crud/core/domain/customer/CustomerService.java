package com.start.crud.core.domain.customer;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CustomerService {

    Mono<Customer> getById(Long id);
    Flux<Customer> getAll();
    Mono<Customer> create(Customer customer);
    Mono<Customer> update(Long id, Customer customer);
    Mono<Void> delete(Long id);
}
