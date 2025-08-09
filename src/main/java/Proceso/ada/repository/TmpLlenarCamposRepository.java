package Proceso.ada.repository;

import Proceso.ada.entity.TmpLlenarCampos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TmpLlenarCamposRepository extends JpaRepository<TmpLlenarCampos, Long> {
}
