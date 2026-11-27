package com.daas.seatgrabbackend.extraComponents;


import com.daas.seatgrabbackend.repo.ownerRepo.OwnerRepo;
import com.daas.seatgrabbackend.repo.userRepo.UserRepo;
import org.springframework.stereotype.Component;

@Component
public class MailNormalization {

    private OwnerRepo ownerRepo;
    private UserRepo userRepo;

    public MailNormalization(OwnerRepo ownerRepo, UserRepo userRepo) {
        this.ownerRepo = ownerRepo;
        this.userRepo = userRepo;
    }

    public boolean UserEmailDuplicateCheck(String email) {
        if (email == null) {
            return false; // or throw an exception, depending on your use case
        }
        String normalizedEmail = email.trim().toLowerCase();

        return userRepo.findUserByEmail(normalizedEmail).isEmpty();
    }

}
