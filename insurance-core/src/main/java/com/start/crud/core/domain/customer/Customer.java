package com.start.crud.core.domain.customer;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    private Long id;
    private CustomerType customerType;
    private String fullName;
    private String companyName;
    private LocalDate dob;
    private String taxCode;
    private String gender;
    private String identityNo;
    private String phone;
    private String email;
    private String address;
    private CustomerStatus status;
}
