package com.start.crud.infra.persistence.customer;

import com.start.crud.core.domain.customer.Customer;
import com.start.crud.core.domain.customer.CustomerStatus;
import com.start.crud.core.domain.customer.CustomerType;
import org.springframework.stereotype.Component;

@Component
public class CustomerEntityMapper {

    public CustomerEntity toEntity(Customer customer) {
        if (customer == null) return null;
        return CustomerEntity.builder()
                .id(customer.getId())
                .customerType(customer.getCustomerType() != null ? customer.getCustomerType().name() : null)
                .fullName(customer.getFullName())
                .companyName(customer.getCompanyName())
                .dob(customer.getDob())
                .taxCode(customer.getTaxCode())
                .gender(customer.getGender())
                .identityNo(customer.getIdentityNo())
                .phone(customer.getPhone())
                .email(customer.getEmail())
                .address(customer.getAddress())
                .status(customer.getStatus() != null ? customer.getStatus().name() : null)
                .build();
    }

    public Customer toDomain(CustomerEntity entity) {
        if (entity == null) return null;
        return Customer.builder()
                .id(entity.getId())
                .customerType(entity.getCustomerType() != null ? CustomerType.valueOf(entity.getCustomerType()) : null)
                .fullName(entity.getFullName())
                .companyName(entity.getCompanyName())
                .dob(entity.getDob())
                .taxCode(entity.getTaxCode())
                .gender(entity.getGender())
                .identityNo(entity.getIdentityNo())
                .phone(entity.getPhone())
                .email(entity.getEmail())
                .address(entity.getAddress())
                .status(entity.getStatus() != null ? CustomerStatus.valueOf(entity.getStatus()) : null)
                .build();
    }
}
