package Proceso.ada.repository;

import Proceso.ada.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {
    
    Optional<Company> findByCodigoCompany(String codigoCompany);
    
    boolean existsByCodigoCompany(String codigoCompany);
    
    @Query("SELECT c.codigoCompany, c.nameCompany, a.appName, v.version " +
           "FROM Company c " +
           "JOIN c.versionCompanies vc " +
           "JOIN vc.version v " +
           "JOIN v.application a " +
           "WHERE c.codigoCompany = :codigoCompany")
    List<Object[]> findCompanyInfoByCodigo(@Param("codigoCompany") String codigoCompany);
}
