package com.start.crud.core.domain.customer;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CustomerRepositoryPort {

    Mono<Customer> findById(Long id);
    Flux<Customer> findAll();
    Mono<Boolean> existsByIdentityNo(String identityNo);
    Mono<Customer> save(Customer customer);
    Mono<Customer> update(Customer customer);
    Mono<Void> deleteById(Long id);
}
