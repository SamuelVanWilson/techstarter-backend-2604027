package id.ac.pgt.techstarter_backend.repository;

import id.ac.pgt.techstarter_backend.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationRepository
        extends JpaRepository<Registration, Long> {
}
