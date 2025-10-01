package Recuperacion_Francicso_Garcia.demo.Repositories;

import Recuperacion_Francicso_Garcia.demo.Entities.ActorEntiy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ActorRepository  extends JpaRepository<ActorEntiy, Long> {
    Page<ActorEntiy> findAll(Pageable pageable);
    boolean existsByNombre(String nombre);
    Optional<ActorEntiy> findByNombre(String nombre);
}
