package Proceso.ada.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "TMP_LLENAR_CAMPOS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TmpLlenarCampos {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "id_company")
    private Long idCompany;
    
    @Column(name = "codigo_company")
    private String codigoCompany;
    
    @Column(name = "name_company")
    private String nameCompany;
    
    @Column(name = "description_company")
    private String descriptionCompany;
    
    @Column(name = "version_id")
    private Long versionId;
    
    @Column(name = "app_id")
    private Long appId;
    
    @Column(name = "version")
    private String version;
    
    @Column(name = "version_description")
    private String versionDescription;
    
    @Column(name = "version_company_id")
    private Long versionCompanyId;
    
    @Column(name = "company_id")
    private Long companyId;
    
    @Column(name = "version_company_description")
    private String versionCompanyDescription;
    
    @Column(name = "app_code")
    private String appCode;
    
    @Column(name = "app_name")
    private String appName;
    
    @Column(name = "app_description")
    private String appDescription;
}
