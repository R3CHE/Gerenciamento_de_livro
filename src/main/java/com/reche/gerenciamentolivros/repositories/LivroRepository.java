package com.reche.gerenciamentolivros.repositories;

import com.reche.gerenciamentolivros.entity.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}
