package br.com.judev.farmacia.repository;

import br.com.judev.farmacia.model.Cargo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CargoRepository extends JpaRepository<Cargo, Long> {
}
