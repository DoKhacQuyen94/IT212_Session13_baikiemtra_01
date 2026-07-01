package org.example.kiemtra.repository;
import org.example.kiemtra.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<User, Long> {}
