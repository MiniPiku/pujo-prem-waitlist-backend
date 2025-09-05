package org.minipiku.emailcollection2.Service;

import org.minipiku.emailcollection2.Entity.EmailEntry;
import org.minipiku.emailcollection2.Repository.EmailRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class EmailService {
    @Autowired
    private EmailRepository emailRepository;

    public EmailEntry saveEmail(String email) {
        if (emailRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already registered!");
        }
        EmailEntry entry = new EmailEntry();
        entry.setEmail(email);
        return emailRepository.save(entry);
    }
}
