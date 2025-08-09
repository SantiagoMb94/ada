package Proceso.ada.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompanyInfoDTO {
    private String codigoCompany;
    private String nameCompany;
    private String appName;
    private String version;
}
