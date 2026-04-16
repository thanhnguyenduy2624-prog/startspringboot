package com.start.crud.core.domain.user;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserRepositoryPort {

    Mono<User> findById(Long id);
    Mono<User> findByUsername(String username);
    Flux<User> findAll();
    Mono<Boolean> existsByUsername(String username);
    Mono<User> save(User user);
    Mono<User> update(User user);
    Mono<Void> deleteById(Long id);
}
