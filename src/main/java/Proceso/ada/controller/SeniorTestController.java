package Proceso.ada.controller;

import Proceso.ada.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/senior-test")
@CrossOrigin(origins = "*")
public class SeniorTestController {
    
    @Autowired
    private DuplicateRemovalService duplicateRemovalService;
    
    @Autowired
    private CalculatorService calculatorService;
    
    @Autowired
    private WordGeneratorService wordGeneratorService;
    
    // PUNTO 1: Eliminación de datos duplicados
    @PostMapping("/remove-duplicates")
    public ResponseEntity<String> removeDuplicates() {
        try {
            duplicateRemovalService.removeDuplicatesWithSQL();
            return ResponseEntity.ok("Datos duplicados eliminados exitosamente");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error al eliminar duplicados: " + e.getMessage());
        }
    }
    
    // PUNTO 2: Calculadora
    @PostMapping("/calculator/add")
    public ResponseEntity<BigDecimal> add(@RequestParam String a, @RequestParam String b) {
        try {
            BigDecimal numA = calculatorService.parseNumber(a);
            BigDecimal numB = calculatorService.parseNumber(b);
            BigDecimal result = calculatorService.add(numA, numB);
            return ResponseEntity.ok(calculatorService.validateResult(result));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("/calculator/subtract")
    public ResponseEntity<BigDecimal> subtract(@RequestParam String a, @RequestParam String b) {
        try {
            BigDecimal numA = calculatorService.parseNumber(a);
            BigDecimal numB = calculatorService.parseNumber(b);
            BigDecimal result = calculatorService.subtract(numA, numB);
            return ResponseEntity.ok(calculatorService.validateResult(result));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("/calculator/multiply")
    public ResponseEntity<BigDecimal> multiply(@RequestParam String a, @RequestParam String b) {
        try {
            BigDecimal numA = calculatorService.parseNumber(a);
            BigDecimal numB = calculatorService.parseNumber(b);
            BigDecimal result = calculatorService.multiply(numA, numB);
            return ResponseEntity.ok(calculatorService.validateResult(result));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("/calculator/divide")
    public ResponseEntity<BigDecimal> divide(@RequestParam String a, @RequestParam String b) {
        try {
            BigDecimal numA = calculatorService.parseNumber(a);
            BigDecimal numB = calculatorService.parseNumber(b);
            BigDecimal result = calculatorService.divide(numA, numB);
            return ResponseEntity.ok(calculatorService.validateResult(result));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("/calculator/sqrt")
    public ResponseEntity<BigDecimal> squareRoot(@RequestParam String number) {
        try {
            BigDecimal num = calculatorService.parseNumber(number);
            BigDecimal result = calculatorService.squareRoot(num);
            return ResponseEntity.ok(calculatorService.validateResult(result));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("/calculator/modulo")
    public ResponseEntity<BigDecimal> modulo(@RequestParam String a, @RequestParam String b) {
        try {
            BigDecimal numA = calculatorService.parseNumber(a);
            BigDecimal numB = calculatorService.parseNumber(b);
            BigDecimal result = calculatorService.modulo(numA, numB);
            return ResponseEntity.ok(calculatorService.validateResult(result));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("/calculator/power")
    public ResponseEntity<BigDecimal> power(@RequestParam String base, @RequestParam String exponent) {
        try {
            BigDecimal numBase = calculatorService.parseNumber(base);
            BigDecimal numExponent = calculatorService.parseNumber(exponent);
            BigDecimal result = calculatorService.power(numBase, numExponent);
            return ResponseEntity.ok(calculatorService.validateResult(result));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    // PUNTO 3: Generador de palabras
    @GetMapping("/word-generator/words")
    public ResponseEntity<List<String>> generateWords() {
        try {
            List<String> words = wordGeneratorService.generateValidWords();
            return ResponseEntity.ok(words);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/word-generator/statistics")
    public ResponseEntity<Map<String, Object>> getCharacterStatistics() {
        try {
            Map<String, Object> stats = wordGeneratorService.getCharacterStatistics();
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/word-generator/explanation")
    public ResponseEntity<String> getApproachExplanation() {
        try {
            String explanation = wordGeneratorService.getApproachExplanation();
            return ResponseEntity.ok(explanation);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
