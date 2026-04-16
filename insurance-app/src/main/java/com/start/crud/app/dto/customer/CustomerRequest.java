package com.start.crud.app.dto.customer;

import com.start.crud.core.domain.customer.CustomerStatus;
import com.start.crud.core.domain.customer.CustomerType;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class CustomerRequest {

    private CustomerType customerType;
    private String fullName;
    private String companyName;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dob;
    private String taxCode;
    private String gender;
    private String identityNo;
    private String phone;
    private String email;
    private String address;
    private CustomerStatus status;
}
