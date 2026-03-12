
package br.senai.estoque.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.senai.estoque.model.Material;

public interface MaterialRepository extends JpaRepository<Material, Long> {}
