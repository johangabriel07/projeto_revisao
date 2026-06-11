package com.moraes.livros.repository;

import com.moraes.livros.model.LivroModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;
import java.util.UUID;

public interface LivroRepository extends JpaRepository<LivroModel, UUID> {
    Optional<LivroModel> findByTitulo(String titulo);
   UserDetails findByLogin(String role);
}

