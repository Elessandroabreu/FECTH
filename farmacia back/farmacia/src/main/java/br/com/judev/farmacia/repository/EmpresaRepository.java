package br.com.judev.farmacia.repository;

import br.com.judev.farmacia.model.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {
}
