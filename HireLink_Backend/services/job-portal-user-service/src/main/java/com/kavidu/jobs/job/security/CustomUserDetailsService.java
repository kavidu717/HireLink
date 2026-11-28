package com.kavidu.jobs.job.security;

import com.kavidu.jobs.job.modal.User;
import com.kavidu.jobs.job.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;


@RequiredArgsConstructor
@Service
public class CustomUserDetailsService implements UserDetailsService {

       private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user= userRepository.findByEmail(username);

          if(user == null){
              throw new UsernameNotFoundException("user not found"+username);
          }

        GrantedAuthority authority=new SimpleGrantedAuthority(user.getRole().toString());
        Collection<GrantedAuthority> grantedAuthorities =Collection.singletonList(authority)




        return null;
    }
}
