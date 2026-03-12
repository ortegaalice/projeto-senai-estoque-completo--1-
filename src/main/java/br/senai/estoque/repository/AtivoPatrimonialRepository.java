
package br.senai.estoque.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.senai.estoque.model.AtivoPatrimonial;

public interface AtivoPatrimonialRepository extends JpaRepository<AtivoPatrimonial, Long> {}
