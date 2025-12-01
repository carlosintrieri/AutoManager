package com.autobots.repositorio;

import com.autobots.modelo.Telefone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelefoneRepositorio extends JpaRepository<Telefone, Long> {
}
