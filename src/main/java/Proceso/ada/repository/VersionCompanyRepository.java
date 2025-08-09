package Proceso.ada.repository;

import Proceso.ada.entity.VersionCompany;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VersionCompanyRepository extends JpaRepository<VersionCompany, Long> {
    
    List<VersionCompany> findByCompany_IdCompany(Long companyId);
    
    List<VersionCompany> findByVersion_VersionId(Long versionId);
    
    Optional<VersionCompany> findByCompany_IdCompanyAndVersion_VersionId(Long companyId, Long versionId);
}
