package Proceso.ada.repository;

import Proceso.ada.entity.Version;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VersionRepository extends JpaRepository<Version, Long> {
    
    List<Version> findByApplication_AppId(Long appId);
}
