package com.example.events;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/registrations")
@CrossOrigin(origins = "*")
public class EventRegistrationController {
    private final EventRegistrationService service;
    private final EventRegistrationRepository repository;

    public EventRegistrationController(EventRegistrationService service, EventRegistrationRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventRegistrationResponse register(@Valid @RequestBody RegistrationRequest request) {
        return service.register(request);
    }

    @GetMapping
    public List<EventRegistrationResponse> list() {
        return repository.findAll().stream()
                .map(EventRegistrationResponse::from)
                .toList();
    }
}
