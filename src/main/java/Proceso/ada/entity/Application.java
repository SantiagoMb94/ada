package Proceso.ada.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Entity
@Table(name = "application")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Application {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "app_id")
    private Long appId;
    
    @Column(name = "app_code", unique = true, nullable = false, length = 50)
    private String appCode;
    
    @Column(name = "app_name", nullable = false, length = 100)
    private String appName;
    
    @Column(name = "app_description", length = 500)
    private String appDescription;
    
    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Version> versions;
}
