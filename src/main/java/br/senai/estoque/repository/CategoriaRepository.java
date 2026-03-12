
package br.senai.estoque.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.senai.estoque.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {}
