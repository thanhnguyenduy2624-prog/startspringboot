package com.start.crud.core.domain.customer;

import com.start.crud.common.exception.BaseException;
import com.start.crud.common.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepositoryPort customerRepository;

    @Override
    public Mono<Customer> getById(Long id) {
        return customerRepository.findById(id)
                .switchIfEmpty(Mono.error(new BaseException(ErrorCode.CUSTOMER_NOT_FOUND)));
    }

    @Override
    public Flux<Customer> getAll() {
        return customerRepository.findAll();
    }

    @Override
    public Mono<Customer> create(Customer customer) {
        return customerRepository.existsByIdentityNo(customer.getIdentityNo())
                .flatMap(exists -> {
                    if (exists) {
                        return Mono.error(new BaseException(ErrorCode.CUSTOMER_ALREADY_EXISTS));
                    }
                    customer.setStatus(CustomerStatus.ACTIVE);
                    return customerRepository.save(customer);
                });
    }

    @Override
    public Mono<Customer> update(Long id, Customer customer) {
        return customerRepository.findById(id)
                .switchIfEmpty(Mono.error(new BaseException(ErrorCode.CUSTOMER_NOT_FOUND)))
                .flatMap(existing -> {
                    customer.setId(id);
                    return customerRepository.update(customer);
                });
    }

    @Override
    public Mono<Void> delete(Long id) {
        return customerRepository.findById(id)
                .switchIfEmpty(Mono.error(new BaseException(ErrorCode.CUSTOMER_NOT_FOUND)))
                .flatMap(existing -> customerRepository.deleteById(id));
    }
}
