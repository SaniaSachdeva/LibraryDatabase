package ca.sheridancollege.sania.services;

import ca.sheridancollege.sania.beans.User;
import ca.sheridancollege.sania.database.DatabaseAccess;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final DatabaseAccess da;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        User user = da.findUserAccount(email);
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }

        List<String> roles = da.getRolesByUserId(user.getUserid());
        List<GrantedAuthority> authorities = new ArrayList<>();

        for (String role : roles) {
            authorities.add(new SimpleGrantedAuthority(role));
        }

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getEncryptedpassword(),
                user.isEnabled(),
                true, true, true,
                authorities
        );
    }
}

