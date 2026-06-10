package com.lunarbase.repository;

import com.lunarbase.model.Recurso;
import com.lunarbase.model.TipoRecurso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecursoRepository extends JpaRepository<Recurso, String> {

    List<Recurso> findByTipo(TipoRecurso tipo);
}
