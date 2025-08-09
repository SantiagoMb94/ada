package Proceso.ada.service;

import Proceso.ada.entity.*;
import Proceso.ada.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class DataProcessingService {
    
    @Autowired
    private TmpLlenarCamposRepository tmpRepository;
    
    @Autowired
    private CompanyRepository companyRepository;
    
    @Autowired
    private ApplicationRepository applicationRepository;
    
    @Autowired
    private VersionRepository versionRepository;
    
    @Autowired
    private VersionCompanyRepository versionCompanyRepository;
    
    /**
     * Procedimiento que procesa los datos del cursor CTemporal (TMP_LLENAR_CAMPOS)
     * e inserta en las 4 tablas principales
     */
    @Transactional
    public void procesarDatosTemporales() {
        // Obtener todos los datos de la tabla temporal
        List<TmpLlenarCampos> datosTemporales = tmpRepository.findAll();
        
        for (TmpLlenarCampos tmp : datosTemporales) {
            try {
                // 1. Insertar o actualizar Company
                Company company = procesarCompany(tmp);
                
                // 2. Insertar o actualizar Application
                Application application = procesarApplication(tmp);
                
                // 3. Insertar o actualizar Version
                Version version = procesarVersion(tmp, application);
                
                // 4. Insertar o actualizar VersionCompany
                procesarVersionCompany(tmp, company, version);
                
            } catch (Exception e) {
                // Log del error pero continuar con el siguiente registro
                System.err.println("Error procesando registro temporal: " + e.getMessage());
            }
        }
    }
    
    private Company procesarCompany(TmpLlenarCampos tmp) {
        Company company;
        
        if (tmp.getIdCompany() != null) {
            // Buscar por ID existente
            Optional<Company> existingCompany = companyRepository.findById(tmp.getIdCompany());
            if (existingCompany.isPresent()) {
                company = existingCompany.get();
                // Actualizar campos
                company.setCodigoCompany(tmp.getCodigoCompany());
                company.setNameCompany(tmp.getNameCompany());
                company.setDescriptionCompany(tmp.getDescriptionCompany());
            } else {
                company = new Company();
                company.setIdCompany(tmp.getIdCompany());
                company.setCodigoCompany(tmp.getCodigoCompany());
                company.setNameCompany(tmp.getNameCompany());
                company.setDescriptionCompany(tmp.getDescriptionCompany());
            }
        } else {
            // Crear nueva company
            company = new Company();
            company.setCodigoCompany(tmp.getCodigoCompany());
            company.setNameCompany(tmp.getNameCompany());
            company.setDescriptionCompany(tmp.getDescriptionCompany());
        }
        
        return companyRepository.save(company);
    }
    
    private Application procesarApplication(TmpLlenarCampos tmp) {
        Application application;
        
        if (tmp.getAppId() != null) {
            Optional<Application> existingApp = applicationRepository.findById(tmp.getAppId());
            if (existingApp.isPresent()) {
                application = existingApp.get();
                application.setAppCode(tmp.getAppCode());
                application.setAppName(tmp.getAppName());
                application.setAppDescription(tmp.getAppDescription());
            } else {
                application = new Application();
                application.setAppId(tmp.getAppId());
                application.setAppCode(tmp.getAppCode());
                application.setAppName(tmp.getAppName());
                application.setAppDescription(tmp.getAppDescription());
            }
        } else {
            application = new Application();
            application.setAppCode(tmp.getAppCode());
            application.setAppName(tmp.getAppName());
            application.setAppDescription(tmp.getAppDescription());
        }
        
        return applicationRepository.save(application);
    }
    
    private Version procesarVersion(TmpLlenarCampos tmp, Application application) {
        Version version;
        
        if (tmp.getVersionId() != null) {
            Optional<Version> existingVersion = versionRepository.findById(tmp.getVersionId());
            if (existingVersion.isPresent()) {
                version = existingVersion.get();
                version.setApplication(application);
                version.setVersion(tmp.getVersion());
                version.setVersionDescription(tmp.getVersionDescription());
            } else {
                version = new Version();
                version.setVersionId(tmp.getVersionId());
                version.setApplication(application);
                version.setVersion(tmp.getVersion());
                version.setVersionDescription(tmp.getVersionDescription());
            }
        } else {
            version = new Version();
            version.setApplication(application);
            version.setVersion(tmp.getVersion());
            version.setVersionDescription(tmp.getVersionDescription());
        }
        
        return versionRepository.save(version);
    }
    
    private void procesarVersionCompany(TmpLlenarCampos tmp, Company company, Version version) {
        VersionCompany versionCompany;
        
        if (tmp.getVersionCompanyId() != null) {
            Optional<VersionCompany> existingVC = versionCompanyRepository.findById(tmp.getVersionCompanyId());
            if (existingVC.isPresent()) {
                versionCompany = existingVC.get();
                versionCompany.setCompany(company);
                versionCompany.setVersion(version);
                versionCompany.setVersionCompanyDescription(tmp.getVersionCompanyDescription());
            } else {
                versionCompany = new VersionCompany();
                versionCompany.setVersionCompanyId(tmp.getVersionCompanyId());
                versionCompany.setCompany(company);
                versionCompany.setVersion(version);
                versionCompany.setVersionCompanyDescription(tmp.getVersionCompanyDescription());
            }
        } else {
            versionCompany = new VersionCompany();
            versionCompany.setCompany(company);
            versionCompany.setVersion(version);
            versionCompany.setVersionCompanyDescription(tmp.getVersionCompanyDescription());
        }
        
        versionCompanyRepository.save(versionCompany);
    }
}
