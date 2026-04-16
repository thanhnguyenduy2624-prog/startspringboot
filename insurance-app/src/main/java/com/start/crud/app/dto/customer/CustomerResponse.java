package com.start.crud.app.dto.customer;

import com.start.crud.core.domain.customer.Customer;
import com.start.crud.core.domain.customer.CustomerStatus;
import com.start.crud.core.domain.customer.CustomerType;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CustomerResponse {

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

    public static CustomerResponse from(Customer c) {
        CustomerResponse res = new CustomerResponse();
        res.id = c.getId();
        res.customerType = c.getCustomerType();
        res.fullName = c.getFullName();
        res.companyName = c.getCompanyName();
        res.dob = c.getDob();
        res.taxCode = c.getTaxCode();
        res.gender = c.getGender();
        res.identityNo = c.getIdentityNo();
        res.phone = c.getPhone();
        res.email = c.getEmail();
        res.address = c.getAddress();
        res.status = c.getStatus();
        return res;
    }
}
