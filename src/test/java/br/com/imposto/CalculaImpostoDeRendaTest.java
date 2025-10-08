package br.com.imposto;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CalculaImpostoDeRendaTest {

    // C6 - Salário inválido
    @Test
    void testC6SalarioNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            CalculaImpostoDeRenda.calcularImposto(-0.01);
        });
    }

    // C1 - Isento
    @Test
    void testC1LimiteInferiorValido() {
        assertEquals(0.0, CalculaImpostoDeRenda.calcularImposto(0), 0.01);
    }

    @Test
    void testC1LimiteSuperiorValido() {
        assertEquals(0.0, CalculaImpostoDeRenda.calcularImposto(2259.20), 0.01);
    }

    @Test
    void testC1LimiteSuperiorInvalido() {
        double esperado = 2259.21 * 0.075 - 169.44;
        assertEquals(esperado, CalculaImpostoDeRenda.calcularImposto(2259.21), 0.01);
    }

    // C2 - 7.5%
    @Test
    void testC2LimiteInferiorValido() {
        double esperado = 2259.21 * 0.075 - 169.44;
        assertEquals(esperado, CalculaImpostoDeRenda.calcularImposto(2259.21), 0.01);
    }

    @Test
    void testC2LimiteSuperiorValido() {
        double esperado = 2826.65 * 0.075 - 169.44;
        assertEquals(esperado, CalculaImpostoDeRenda.calcularImposto(2826.65), 0.01);
    }

    @Test
    void testC2LimiteSuperiorInvalido() {
        double esperado = 2826.66 * 0.15 - 381.44;
        assertEquals(esperado, CalculaImpostoDeRenda.calcularImposto(2826.66), 0.01);
    }

    // C3 - 15%
    @Test
    void testC3LimiteInferiorValido() {
        double esperado = 2826.66 * 0.15 - 381.44;
        assertEquals(esperado, CalculaImpostoDeRenda.calcularImposto(2826.66), 0.01);
    }

    @Test
    void testC3LimiteSuperiorValido() {
        double esperado = 3751.05 * 0.15 - 381.44;
        assertEquals(esperado, CalculaImpostoDeRenda.calcularImposto(3751.05), 0.01);
    }

    @Test
    void testC3LimiteSuperiorInvalido() {
        double esperado = 3751.06 * 0.225 - 682.77;
        assertEquals(esperado, CalculaImpostoDeRenda.calcularImposto(3751.06), 0.01);
    }

    
    // C4 - 22.5%
    @Test
    void testC4LimiteInferiorValido() {
        double esperado = 3751.06 * 0.225 - 682.77;
        assertEquals(esperado, CalculaImpostoDeRenda.calcularImposto(3751.06), 0.01);
    }

    @Test
    void testC4LimiteSuperiorValido() {
        double esperado = 4664.68 * 0.225 - 682.77;
        assertEquals(esperado, CalculaImpostoDeRenda.calcularImposto(4664.68), 0.01);
    }

    @Test
    void testC4LimiteSuperiorInvalido() {
        double esperado = 4664.69 * 0.275 - 896.00;
        assertEquals(esperado, CalculaImpostoDeRenda.calcularImposto(4664.69), 0.01);
    }

    
    // C5 - 27.5%
    @Test
    void testC5LimiteInferiorValido() {
        double esperado = 4664.69 * 0.275 - 896.00;
        assertEquals(esperado, CalculaImpostoDeRenda.calcularImposto(4664.69), 0.01);
    }

    @Test
    void testC5ValorAlto() {
        double esperado = 20000 * 0.275 - 896.00;
        assertEquals(esperado, CalculaImpostoDeRenda.calcularImposto(20000), 0.01);
    }
}
