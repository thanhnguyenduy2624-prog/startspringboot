package com.start.crud.infra.persistence.user;

import com.start.crud.core.domain.user.User;
import com.start.crud.core.domain.user.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepositoryPort {

    private final UserMapper userMapper;
    private final UserEntityMapper userEntityMapper;

    @Override
    public Mono<User> findById(Long id) {
        return Mono.fromCallable(() -> userMapper.findById(id)
                        .map(userEntityMapper::toDomain)
                        .orElse(null))
                .subscribeOn(Schedulers.boundedElastic());
    }

    @Override
    public Mono<User> findByUsername(String username) {
        return Mono.fromCallable(() -> userMapper.findByUsername(username)
                        .map(userEntityMapper::toDomain)
                        .orElse(null))
                .subscribeOn(Schedulers.boundedElastic());
    }

    @Override
    public Flux<User> findAll() {
        return Mono.fromCallable(userMapper::findAll)
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(list -> Flux.fromIterable(list)
                        .map(userEntityMapper::toDomain));
    }

    @Override
    public Mono<Boolean> existsByUsername(String username) {
        return Mono.fromCallable(() -> userMapper.countByUsername(username) > 0)
                .subscribeOn(Schedulers.boundedElastic());
    }

    @Override
    public Mono<User> save(User user) {
        return Mono.fromCallable(() -> {
                    UserEntity entity = userEntityMapper.toEntity(user);
                    userMapper.insert(entity);
                    return userEntityMapper.toDomain(entity);
                })
                .subscribeOn(Schedulers.boundedElastic());
    }

    @Override
    public Mono<User> update(User user) {
        return Mono.fromCallable(() -> {
                    UserEntity entity = userEntityMapper.toEntity(user);
                    userMapper.update(entity);
                    return userEntityMapper.toDomain(entity);
                })
                .subscribeOn(Schedulers.boundedElastic());
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return Mono.fromRunnable(() -> userMapper.deleteById(id))
                .subscribeOn(Schedulers.boundedElastic())
                .then();
    }
}
