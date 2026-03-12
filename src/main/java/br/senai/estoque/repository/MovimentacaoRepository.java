
package br.senai.estoque.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.senai.estoque.model.Movimentacao;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {}
