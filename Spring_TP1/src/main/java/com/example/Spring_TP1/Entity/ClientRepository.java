package com.example.Spring_TP1.Entity;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ClientRepository extends CrudRepository<Client, Long> {
    @Query("SELECT email, password FROM Client where email=:email and password=:password")
    Client ClientFindByEmail(@Param("email") String email, @Param("password") String password);
}
