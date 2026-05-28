package com.carla.vendasapi.repository;

import com.carla.vendasapi.entity.Venda;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendaRepository extends JpaRepository<Venda, Long> {
}
