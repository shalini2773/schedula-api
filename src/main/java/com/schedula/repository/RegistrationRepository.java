package com.schedula.repository;

import com.schedula.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Integer> {
    List<Registration> findByEvent_EventId(int eventId);
    List<Registration> findByUser_UserId(int userId);
    Optional<Registration> findByEvent_EventIdAndUser_UserId(int eventId, int userId);
}
