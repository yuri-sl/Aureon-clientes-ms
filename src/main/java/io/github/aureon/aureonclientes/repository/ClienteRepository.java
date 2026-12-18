package io.github.aureon.aureonclientes.repository;

import io.github.aureon.aureonclientes.model.Clientes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Clientes,Long> {
}
