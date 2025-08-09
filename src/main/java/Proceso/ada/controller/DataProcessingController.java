package Proceso.ada.controller;

import Proceso.ada.entity.TmpLlenarCampos;
import Proceso.ada.service.DataProcessingService;
import Proceso.ada.service.DuplicateRemovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/data-processing")
@CrossOrigin(origins = "*")
public class DataProcessingController {
    
    @Autowired
    private DataProcessingService dataProcessingService;
    
    @Autowired
    private DuplicateRemovalService duplicateRemovalService;
    
    // PUNTO 3 JUNIOR: Procesar datos temporales
    @PostMapping("/process-temporary-data")
    public ResponseEntity<String> processTemporaryData() {
        try {
            dataProcessingService.procesarDatosTemporales();
            return ResponseEntity.ok("Datos temporales procesados exitosamente");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error al procesar datos: " + e.getMessage());
        }
    }
    
    // Endpoint para llenar datos de prueba en la tabla temporal
    @PostMapping("/fill-temp-data")
    public ResponseEntity<String> fillTempData() {
        try {
            // Aquí se podrían insertar datos de prueba
            // Por ahora solo retornamos un mensaje
            return ResponseEntity.ok("Endpoint para llenar datos temporales de prueba");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
    
    // Endpoint para eliminar duplicados (PUNTO 1 SENIOR)
    @PostMapping("/remove-duplicates")
    public ResponseEntity<String> removeDuplicates() {
        try {
            duplicateRemovalService.removeDuplicatesWithSQL();
            return ResponseEntity.ok("Duplicados eliminados exitosamente");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error al eliminar duplicados: " + e.getMessage());
        }
    }
}
