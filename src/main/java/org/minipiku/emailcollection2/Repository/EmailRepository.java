package org.minipiku.emailcollection2.Repository;

import org.minipiku.emailcollection2.Entity.EmailEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailRepository extends JpaRepository<EmailEntry, Long> {
    boolean existsByEmail(String email);
}
