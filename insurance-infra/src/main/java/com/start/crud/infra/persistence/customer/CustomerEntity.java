package com.start.crud.infra.persistence.customer;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerEntity {

    private Long id;
    private String customerType;
    private String fullName;
    private String companyName;
    private LocalDate dob;
    private String taxCode;
    private String gender;
    private String identityNo;
    private String phone;
    private String email;
    private String address;
    private String status;
}
