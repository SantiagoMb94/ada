package Proceso.ada.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Entity
@Table(name = "company")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Company {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_company")
    private Long idCompany;
    
    @Column(name = "codigo_company", unique = true, nullable = false, length = 50)
    private String codigoCompany;
    
    @Column(name = "name_company", nullable = false, length = 100)
    private String nameCompany;
    
    @Column(name = "description_company", length = 500)
    private String descriptionCompany;
    
    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<VersionCompany> versionCompanies;
}
