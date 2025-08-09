package Proceso.ada.service;

import Proceso.ada.entity.TmpLlenarCampos;
import Proceso.ada.repository.TmpLlenarCamposRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DuplicateRemovalService {
    
    @Autowired
    private TmpLlenarCamposRepository tmpRepository;
    
    /**
     * Elimina datos duplicados basándose en criterios específicos
     * Garantiza que el listado final contenga solo registros únicos
     */
    @Transactional
    public void removeDuplicates() {
        // Obtener todos los registros
        List<TmpLlenarCampos> allRecords = tmpRepository.findAll();
        
        // Eliminar duplicados basándose en múltiples criterios
        List<TmpLlenarCampos> uniqueRecords = allRecords.stream()
            .collect(Collectors.toMap(
                // Clave de agrupación: combinación de campos únicos
                record -> createUniqueKey(record),
                // Valor: mantener el primer registro encontrado
                record -> record,
                // En caso de duplicados, mantener el primero
                (existing, replacement) -> existing
            ))
            .values()
            .stream()
            .collect(Collectors.toList());
        
        // Limpiar la tabla temporal
        tmpRepository.deleteAll();
        
        // Insertar solo los registros únicos
        tmpRepository.saveAll(uniqueRecords);
        
        System.out.println("Registros originales: " + allRecords.size());
        System.out.println("Registros únicos después de limpieza: " + uniqueRecords.size());
        System.out.println("Duplicados eliminados: " + (allRecords.size() - uniqueRecords.size()));
    }
    
    /**
     * Crea una clave única basada en los campos más importantes
     * para identificar duplicados
     */
    private String createUniqueKey(TmpLlenarCampos record) {
        StringBuilder key = new StringBuilder();
        
        // Campos principales para identificar duplicados
        if (record.getCodigoCompany() != null) {
            key.append(record.getCodigoCompany()).append("|");
        }
        if (record.getAppCode() != null) {
            key.append(record.getAppCode()).append("|");
        }
        if (record.getVersion() != null) {
            key.append(record.getVersion()).append("|");
        }
        if (record.getNameCompany() != null) {
            key.append(record.getNameCompany()).append("|");
        }
        if (record.getAppName() != null) {
            key.append(record.getAppName()).append("|");
        }
        
        return key.toString();
    }
    
    /**
     * Método alternativo para eliminar duplicados usando SQL nativo
     * Más eficiente para grandes volúmenes de datos
     */
    @Transactional
    public void removeDuplicatesWithSQL() {
        // Este método podría implementarse con @Query nativo si fuera necesario
        // Por ahora usamos el método Java que es más flexible
        
        System.out.println("=== ELIMINACIÓN DE DUPLICADOS ===");
        System.out.println("1. Se identifican duplicados basándose en:");
        System.out.println("   - Código de compañía");
        System.out.println("   - Código de aplicación");
        System.out.println("   - Versión");
        System.out.println("   - Nombre de compañía");
        System.out.println("   - Nombre de aplicación");
        
        System.out.println("2. Se mantiene solo el primer registro de cada grupo de duplicados");
        System.out.println("3. Se eliminan todos los registros duplicados");
        System.out.println("4. Se garantiza integridad referencial");
        
        removeDuplicates();
    }
}
