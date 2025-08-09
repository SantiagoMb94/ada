package Proceso.ada.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class CalculatorService {
    
    /**
     * Realiza la suma de dos números
     */
    public BigDecimal add(BigDecimal a, BigDecimal b) {
        validateOperands(a, b);
        return a.add(b);
    }
    
    /**
     * Realiza la resta de dos números
     */
    public BigDecimal subtract(BigDecimal a, BigDecimal b) {
        validateOperands(a, b);
        return a.subtract(b);
    }
    
    /**
     * Realiza la multiplicación de dos números
     */
    public BigDecimal multiply(BigDecimal a, BigDecimal b) {
        validateOperands(a, b);
        return a.multiply(b);
    }
    
    /**
     * Realiza la división de dos números
     */
    public BigDecimal divide(BigDecimal a, BigDecimal b) {
        validateOperands(a, b);
        
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("No se puede dividir por cero");
        }
        
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
    
    /**
     * Calcula la raíz cuadrada de un número
     */
    public BigDecimal squareRoot(BigDecimal number) {
        validateOperand(number);
        
        if (number.compareTo(BigDecimal.ZERO) < 0) {
            throw new ArithmeticException("No se puede calcular la raíz cuadrada de un número negativo");
        }
        
        if (number.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        
        // Algoritmo de Newton para calcular raíz cuadrada
        BigDecimal x = number;
        BigDecimal y = BigDecimal.ZERO;
        BigDecimal epsilon = new BigDecimal("0.0000000001");
        
        while (x.subtract(y).abs().compareTo(epsilon) > 0) {
            y = x;
            x = number.divide(x, 20, RoundingMode.HALF_UP).add(x).divide(new BigDecimal("2"), 20, RoundingMode.HALF_UP);
        }
        
        return x.setScale(10, RoundingMode.HALF_UP);
    }
    
    /**
     * Calcula el módulo (resto de la división)
     */
    public BigDecimal modulo(BigDecimal a, BigDecimal b) {
        validateOperands(a, b);
        
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("No se puede calcular el módulo con divisor cero");
        }
        
        return a.remainder(b);
    }
    
    /**
     * Calcula la potencia de un número
     */
    public BigDecimal power(BigDecimal base, BigDecimal exponent) {
        validateOperands(base, exponent);
        
        if (exponent.scale() > 0) {
            throw new ArithmeticException("El exponente debe ser un número entero");
        }
        
        int exp = exponent.intValue();
        
        if (exp < 0) {
            if (base.compareTo(BigDecimal.ZERO) == 0) {
                throw new ArithmeticException("No se puede calcular 0 elevado a un exponente negativo");
            }
            return BigDecimal.ONE.divide(base.pow(-exp), 10, RoundingMode.HALF_UP);
        }
        
        return base.pow(exp);
    }
    
    /**
     * Valida que los operandos no sean nulos
     */
    private void validateOperands(BigDecimal a, BigDecimal b) {
        validateOperand(a);
        validateOperand(b);
    }
    
    /**
     * Valida que un operando no sea nulo
     */
    private void validateOperand(BigDecimal operand) {
        if (operand == null) {
            throw new IllegalArgumentException("El operando no puede ser nulo");
        }
    }
    
    /**
     * Convierte String a BigDecimal con validación
     */
    public BigDecimal parseNumber(String numberStr) {
        if (numberStr == null || numberStr.trim().isEmpty()) {
            throw new IllegalArgumentException("El número no puede estar vacío");
        }
        
        try {
            return new BigDecimal(numberStr.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Formato de número inválido: " + numberStr);
        }
    }
    
    /**
     * Valida que el resultado no exceda los límites
     */
    public BigDecimal validateResult(BigDecimal result) {
        if (result == null) {
            throw new ArithmeticException("El resultado no puede ser nulo");
        }
        
        // Verificar que no exceda los límites de BigDecimal
        try {
            result.doubleValue();
        } catch (Exception e) {
            throw new ArithmeticException("El resultado es demasiado grande o pequeño");
        }
        
        return result;
    }
}
