package com.market.market;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.market.market.Entity.User;
import com.market.market.Entity.UserPrincipal;
import com.market.market.Repository.UserRepository;




@Service
public class userDetailsService implements UserDetailsService {
   

    @Autowired
    private UserRepository userrepo;

    @Override
   public UserDetails loadUserByUsername(String fullname) throws UsernameNotFoundException{
     
    User user = userrepo.findByFullname(fullname);
    if( user == null ){
        System.out.println("user not found");
        throw new UsernameNotFoundException("user not found");
    }
    return new UserPrincipal(user);
   }
}
