package com.market.market.Entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table (name="users")
public class User {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
    @Column(name="fullname",nullable = false)
    private String fullname ;
    @Column(name="email" ,nullable = false)
    private String email;
    @Column(name="phone_number",nullable = false)
    private String phone_number;
    @Column(name="password" ,nullable = false, unique = false)
    private String password;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;
    @Column(name="isactive" ,nullable = false)
    private Boolean isactive;
    @Column(name="created_at" ,nullable = false, updatable = false)
    private LocalDateTime createdAt;
    @Column(name="updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void createdAt(){
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if(this.isactive == null){
            this.isactive=true;
        }
        if(this.role == null){
            this.role = UserRole.Customer;
        }
    }

    @PreUpdate
    public void updatedAt(){
        updatedAt = LocalDateTime.now();
    }

    public User(String email2, String fullname2, String phone_number2, String password2) {
    this.email = email2;
    this.fullname = fullname2;
    this.phone_number = phone_number2;
    this.password = password2;
    
    }
    
}
