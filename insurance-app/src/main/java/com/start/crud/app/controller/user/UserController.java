package com.start.crud.app.controller.user;

import com.start.crud.app.dto.user.UserRequest;
import com.start.crud.app.dto.user.UserResponse;
import com.start.crud.core.domain.user.User;
import com.start.crud.core.domain.user.UserService;
import com.start.crud.core.domain.user.UserStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // ─── Full page ────────────────────────────────────────────────────────────

    @GetMapping
    public Mono<String> listPage(Model model) {
        return userService.getAll()
                .map(UserResponse::from)
                .collectList()
                .doOnNext(list -> model.addAttribute("users", list))
                .thenReturn("user/users");
    }

    // ─── Drawer form fragments (HTMX) ─────────────────────────────────────────

    @GetMapping("/new/form")
    public Mono<String> newForm(Model model) {
        model.addAttribute("user", new UserResponse());
        model.addAttribute("statuses", UserStatus.values());
        return Mono.just("user/fragments/user-form :: userForm");
    }

    @GetMapping("/{id}/form")
    public Mono<String> editForm(@PathVariable("id") Long id, Model model) {
        return userService.getById(id)
                .map(UserResponse::from)
                .doOnNext(user -> {
                    model.addAttribute("user", user);
                    model.addAttribute("statuses", UserStatus.values());
                })
                .thenReturn("user/fragments/user-form :: userForm");
    }

    // ─── Mutation fragments (HTMX) ────────────────────────────────────────────

    @PostMapping
    public Mono<String> create(UserRequest request, Model model) {
        return userService.create(toUser(request))
                .then(reloadTable(model));
    }

    @PutMapping("/{id}")
    public Mono<String> update(@PathVariable("id") Long id, UserRequest request, Model model) {
        return userService.update(id, toUser(request))
                .then(reloadTable(model));
    }

    @DeleteMapping("/{id}")
    public Mono<String> delete(@PathVariable("id") Long id, Model model) {
        return userService.delete(id)
                .then(reloadTable(model));
    }

    // ─── Helpers ──────────────────────────────────────────────────────────────

    private Mono<String> reloadTable(Model model) {
        return userService.getAll()
                .map(UserResponse::from)
                .collectList()
                .doOnNext(list -> model.addAttribute("users", list))
                .thenReturn("user/fragments/user-table :: userTable");
    }

    private User toUser(UserRequest req) {
        return User.builder()
                .username(req.getUsername())
                .fullName(req.getFullName())
                .email(req.getEmail())
                .phone(req.getPhone())
                .passwordHash(req.getPasswordHash())
                .status(req.getStatus())
                .build();
    }
}
