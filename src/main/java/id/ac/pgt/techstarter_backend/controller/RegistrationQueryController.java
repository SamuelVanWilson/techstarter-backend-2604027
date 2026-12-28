package id.ac.pgt.techstarter_backend.controller;

import java.util.List;
import id.ac.pgt.techstarter_backend.model.Registration;
import id.ac.pgt.techstarter_backend.repository.RegistrationRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationQueryController {
    private final RegistrationRepository repository;

    public RegistrationQueryController(RegistrationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Registration> findAll() {
        return repository.findAll();
    }
}
