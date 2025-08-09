package Proceso.ada.service;

import Proceso.ada.dto.CompanyInfoDTO;
import Proceso.ada.entity.Company;
import Proceso.ada.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyService {
    
    @Autowired
    private CompanyRepository companyRepository;
    
    public Company createCompany(Company company) throws Exception {
        if (company.getCodigoCompany() == null || company.getCodigoCompany().trim().isEmpty()) {
            throw new Exception("El código de la compañía es obligatorio");
        }
        
        if (company.getNameCompany() == null || company.getNameCompany().trim().isEmpty()) {
            throw new Exception("El nombre de la compañía es obligatorio");
        }
        
        // Verificar que el código no exista
        if (companyRepository.existsByCodigoCompany(company.getCodigoCompany())) {
            throw new Exception("Ya existe una compañía con el código: " + company.getCodigoCompany());
        }
        
        return companyRepository.save(company);
    }
    
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }
    
    public Company getCompanyById(Long id) throws Exception {
        Optional<Company> company = companyRepository.findById(id);
        if (company.isPresent()) {
            return company.get();
        } else {
            throw new Exception("Compañía no encontrada con ID: " + id);
        }
    }
    
    public Company updateCompany(Long id, Company companyDetails) throws Exception {
        Optional<Company> companyOpt = companyRepository.findById(id);
        if (companyOpt.isPresent()) {
            Company company = companyOpt.get();
            
            // Verificar que el nuevo código no exista en otra compañía
            if (companyDetails.getCodigoCompany() != null && 
                !companyDetails.getCodigoCompany().equals(company.getCodigoCompany()) &&
                companyRepository.existsByCodigoCompany(companyDetails.getCodigoCompany())) {
                throw new Exception("Ya existe una compañía con el código: " + companyDetails.getCodigoCompany());
            }
            
            company.setCodigoCompany(companyDetails.getCodigoCompany());
            company.setNameCompany(companyDetails.getNameCompany());
            company.setDescriptionCompany(companyDetails.getDescriptionCompany());
            
            return companyRepository.save(company);
        } else {
            throw new Exception("Compañía no encontrada con ID: " + id);
        }
    }
    
    public void deleteCompany(Long id) throws Exception {
        Optional<Company> company = companyRepository.findById(id);
        if (company.isPresent()) {
            companyRepository.deleteById(id);
        } else {
            throw new Exception("Compañía no encontrada con ID: " + id);
        }
    }
    
    public CompanyInfoDTO getCompanyInfoByCodigo(String codigoCompany) throws Exception {
        List<Object[]> results = companyRepository.findCompanyInfoByCodigo(codigoCompany);
        
        if (results.isEmpty()) {
            throw new Exception("No se encontró información para la compañía con código: " + codigoCompany);
        }
        
        // Tomar el primer resultado (asumiendo que solo debe haber uno por código)
        Object[] result = results.get(0);
        
        CompanyInfoDTO dto = new CompanyInfoDTO();
        dto.setCodigoCompany((String) result[0]);
        dto.setNameCompany((String) result[1]);
        dto.setAppName((String) result[2]);
        dto.setVersion((String) result[3]);
        
        return dto;
    }
}
