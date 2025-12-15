package com.example.demo.repositorys;

import com.example.demo.models.User;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;

@Registered
public interface UserRepository extends JpaRepository<User, Long> {
    public User findByCpf(Long cpf);
}
