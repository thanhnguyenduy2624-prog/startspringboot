package com.start.crud.app.controller.customer;

import com.start.crud.app.dto.customer.CustomerRequest;
import com.start.crud.app.dto.customer.CustomerResponse;
import com.start.crud.core.domain.customer.Customer;
import com.start.crud.core.domain.customer.CustomerService;
import com.start.crud.core.domain.customer.CustomerStatus;
import com.start.crud.core.domain.customer.CustomerType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@Controller
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    // ─── Full page ────────────────────────────────────────────────────────────

    @GetMapping
    public Mono<String> listPage(Model model) {
        return customerService.getAll()
                .map(CustomerResponse::from)
                .collectList()
                .doOnNext(list -> model.addAttribute("customers", list))
                .thenReturn("customer/customers");
    }

    // ─── Drawer form fragments (HTMX) ─────────────────────────────────────────

    @GetMapping("/new/form")
    public Mono<String> newForm(Model model) {
        model.addAttribute("customer", new CustomerResponse());
        model.addAttribute("customerTypes", CustomerType.values());
        model.addAttribute("statuses", CustomerStatus.values());
        return Mono.just("static/js/customer/fragments/customer-form :: customerForm");
    }

    @GetMapping("/{id}/form")
    public Mono<String> editForm(@PathVariable("id") Long id, Model model) {
        return customerService.getById(id)
                .map(CustomerResponse::from)
                .doOnNext(customer -> {
                    model.addAttribute("customer", customer);
                    model.addAttribute("customerTypes", CustomerType.values());
                    model.addAttribute("statuses", CustomerStatus.values());
                })
                .thenReturn("customer/fragments/customer-form :: customerForm");
    }

    // ─── Mutation fragments (HTMX) ────────────────────────────────────────────

    @PostMapping
    public Mono<String> create(CustomerRequest request, Model model) {
        return customerService.create(toCustomer(request))
                .then(reloadTable(model));
    }

    @PutMapping("/{id}")
    public Mono<String> update(@PathVariable("id") Long id, CustomerRequest request, Model model) {
        return customerService.update(id, toCustomer(request))
                .then(reloadTable(model));
    }

    @DeleteMapping("/{id}")
    public Mono<String> delete(@PathVariable("id") Long id, Model model) {
        return customerService.delete(id)
                .then(reloadTable(model));
    }

    // ─── Helpers ──────────────────────────────────────────────────────────────

    private Mono<String> reloadTable(Model model) {
        return customerService.getAll()
                .map(CustomerResponse::from)
                .collectList()
                .doOnNext(list -> model.addAttribute("customers", list))
                .thenReturn("static/js/customer/fragments/customer-table :: customerTable");
    }

    private Customer toCustomer(CustomerRequest req) {
        return Customer.builder()
                .customerType(req.getCustomerType())
                .fullName(req.getFullName())
                .companyName(blankToNull(req.getCompanyName()))
                .dob(req.getDob())
                .taxCode(blankToNull(req.getTaxCode()))
                .gender(blankToNull(req.getGender()))
                .identityNo(blankToNull(req.getIdentityNo()))
                .phone(blankToNull(req.getPhone()))
                .email(blankToNull(req.getEmail()))
                .address(blankToNull(req.getAddress()))
                .status(req.getStatus())
                .build();
    }

    private String blankToNull(String value) {
        return (value != null && !value.isBlank()) ? value : null;
    }
}
