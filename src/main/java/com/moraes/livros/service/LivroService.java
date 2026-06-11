package com.moraes.livros.service;

import com.moraes.livros.model.LivroModel;
import com.moraes.livros.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class LivroService implements UserDetailsService {
    @Autowired
    private LivroRepository livroRepository;

    public LivroModel criarLivro(LivroModel livroModel) {
        return livroRepository.save(livroModel);
    }

    public List<LivroModel> findAll() {
        return livroRepository.findAll();
    }

    public Optional<LivroModel> buscarIdLivro(UUID id) {
        return livroRepository.findById(id);
    }

    public Optional<LivroModel> findByTitulo(String titulo) {
        return livroRepository.findByTitulo(titulo);
    }

    public void deletarLivro(UUID id) {
        livroRepository.deleteById(id);
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return null;
    }
}
