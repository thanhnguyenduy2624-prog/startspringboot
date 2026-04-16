package com.start.crud.core.domain.user;

import com.start.crud.common.exception.BaseException;
import com.start.crud.common.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepositoryPort userRepository;

    @Override
    public Mono<User> getById(Long id) {
        return userRepository.findById(id)
                .switchIfEmpty(Mono.error(new BaseException(ErrorCode.USER_NOT_FOUND)));
    }

    @Override
    public Flux<User> getAll() {
        return userRepository.findAll();
    }

    @Override
    public Mono<User> create(User user) {
        return userRepository.existsByUsername(user.getUsername())
                .flatMap(exists -> {
                    if (exists) {
                        return Mono.error(new BaseException(ErrorCode.USER_ALREADY_EXISTS));
                    }
                    user.setStatus(UserStatus.ACTIVE);
                    return userRepository.save(user);
                });
    }

    @Override
    public Mono<User> update(Long id, User user) {
        return userRepository.findById(id)
                .switchIfEmpty(Mono.error(new BaseException(ErrorCode.USER_NOT_FOUND)))
                .flatMap(existing -> {
                    user.setId(id);
                    if (user.getPasswordHash() == null) {
                        user.setPasswordHash(existing.getPasswordHash());
                    }
                    return userRepository.update(user);
                });
    }

    @Override
    public Mono<Void> delete(Long id) {
        return userRepository.findById(id)
                .switchIfEmpty(Mono.error(new BaseException(ErrorCode.USER_NOT_FOUND)))
                .flatMap(existing -> userRepository.deleteById(id));
    }
}
