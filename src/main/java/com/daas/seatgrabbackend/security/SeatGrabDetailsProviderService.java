package com.daas.seatgrabbackend.security;

import com.daas.seatgrabbackend.models.Owner;
import com.daas.seatgrabbackend.models.User;
import com.daas.seatgrabbackend.repo.ownerRepo.OwnerRepo;
import com.daas.seatgrabbackend.repo.userRepo.UserRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SeatGrabDetailsProviderService implements UserDetailsService {

    private final UserRepo userRepo;
    private final OwnerRepo ownerRepo;

    public SeatGrabDetailsProviderService(UserRepo userRepo, OwnerRepo ownerRepo) {
        this.userRepo = userRepo;
        this.ownerRepo = ownerRepo;
    }


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Optional<User> user = userRepo.findUserByEmail(email);
        Optional<Owner> owner = ownerRepo.findOwnerByEmail(email);

        if(user.isPresent() && owner.isPresent()){
            throw new UsernameNotFoundException("Ambiguous account identity");
        }

        if(user.isPresent()){
            User account = user.get();

            return new SeatGrabDetailsProvider(
                    account.getId(),
                    account.getEmail(),
                    account.getPassword(),
                    account.getRole()
            );
        }

        if (owner.isPresent()){
            Owner account = owner.get();

            return new SeatGrabDetailsProvider(
                    account.getId(),
                    account.getEmail(),
                    account.getPassword(),
                    account.getRole()
            );
        }

        throw new UsernameNotFoundException(
                "Account not found!"
        );
    }
}
