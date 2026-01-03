package com.market.market.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.market.market.Entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
    User findByFullname(String fullname);
}
