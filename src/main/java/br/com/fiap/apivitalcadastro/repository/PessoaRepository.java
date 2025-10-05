package br.com.fiap.apivitalcadastro.repository;

import br.com.fiap.apivitalcadastro.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {



}
