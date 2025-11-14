package com.ms_operacion.MsOperacion.repository;

import com.ms_operacion.MsOperacion.model.Operacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OperacionRepository extends JpaRepository<Operacion, Long> {
}
