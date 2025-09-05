package org.minipiku.emailcollection2.Controller;

import jakarta.validation.Valid;
import org.minipiku.emailcollection2.Entity.EmailEntry;
import org.minipiku.emailcollection2.Service.EmailService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/waitlist")
@CrossOrigin(origins = "*") // allow frontend to send requests
public class EmailController {

    @Autowired
    private EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping
    public EmailEntry addEmail(@Valid @RequestBody EmailEntry emailRequest) {
        return emailService.saveEmail(emailRequest.getEmail());
    }
}

