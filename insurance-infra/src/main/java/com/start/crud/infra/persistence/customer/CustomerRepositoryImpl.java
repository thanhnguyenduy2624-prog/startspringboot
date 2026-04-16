package com.start.crud.infra.persistence.customer;

import com.start.crud.core.domain.customer.Customer;
import com.start.crud.core.domain.customer.CustomerRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Repository
@RequiredArgsConstructor
public class CustomerRepositoryImpl implements CustomerRepositoryPort {

    private final CustomerMapper customerMapper;
    private final CustomerEntityMapper customerEntityMapper;

    @Override
    public Mono<Customer> findById(Long id) {
        return Mono.fromCallable(() -> customerMapper.findById(id)
                        .map(customerEntityMapper::toDomain)
                        .orElse(null))
                .subscribeOn(Schedulers.boundedElastic());
    }

    @Override
    public Flux<Customer> findAll() {
        return Mono.fromCallable(customerMapper::findAll)
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(list -> Flux.fromIterable(list)
                        .map(customerEntityMapper::toDomain));
    }

    @Override
    public Mono<Boolean> existsByIdentityNo(String identityNo) {
        return Mono.fromCallable(() -> customerMapper.countByIdentityNo(identityNo) > 0)
                .subscribeOn(Schedulers.boundedElastic());
    }

    @Override
    public Mono<Customer> save(Customer customer) {
        return Mono.fromCallable(() -> {
                    CustomerEntity entity = customerEntityMapper.toEntity(customer);
                    customerMapper.insert(entity);
                    return customerEntityMapper.toDomain(entity);
                })
                .subscribeOn(Schedulers.boundedElastic());
    }

    @Override
    public Mono<Customer> update(Customer customer) {
        return Mono.fromCallable(() -> {
                    CustomerEntity entity = customerEntityMapper.toEntity(customer);
                    customerMapper.update(entity);
                    return customerEntityMapper.toDomain(entity);
                })
                .subscribeOn(Schedulers.boundedElastic());
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return Mono.fromRunnable(() -> customerMapper.deleteById(id))
                .subscribeOn(Schedulers.boundedElastic())
                .then();
    }
}
