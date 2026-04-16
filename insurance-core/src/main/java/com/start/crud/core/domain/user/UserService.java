package com.start.crud.core.domain.user;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserService {

    Mono<User> getById(Long id);
    Flux<User> getAll();
    Mono<User> create(User user);
    Mono<User> update(Long id, User user);
    Mono<Void> delete(Long id);
}
