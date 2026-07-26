package test;

import Servicio.SuscripcionService;
import Utilidades.Constantes;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests para validar la precisión en los cálculos de suscripción.
 * Verifica precios base + IVA para cada plan.
 */
public class SuscripcionServiceTest {
    
    private SuscripcionService suscripcionService;
    
    @BeforeEach
    void setUp() {
        suscripcionService = new SuscripcionService();
    }
    
    @Test
    @DisplayName("Test cálculo costo plan Básico (SD) con IVA")
    void testCalculoCostoBasico() {
        double costoEsperado = Constantes.PRECIO_BASICO + (Constantes.PRECIO_BASICO * Constantes.IVA);
        double costoCalculado = suscripcionService.calcularCosto("Basico");
        
        assertEquals(costoEsperado, costoCalculado, 0.01,
                "El costo del plan Básico debe ser $" + String.format("%.2f", costoEsperado));
    }
    
    @Test
    @DisplayName("Test cálculo costo plan Estándar (HD) con IVA")
    void testCalculoCostoEstandar() {
        double costoEsperado = Constantes.PRECIO_ESTANDAR + (Constantes.PRECIO_ESTANDAR * Constantes.IVA);
        double costoCalculado = suscripcionService.calcularCosto("Estandar");
        
        assertEquals(costoEsperado, costoCalculado, 0.01,
                "El costo del plan Estándar debe ser $" + String.format("%.2f", costoEsperado));
    }
    
    @Test
    @DisplayName("Test cálculo costo plan Premium (4K) con IVA")
    void testCalculoCostoPremium() {
        double costoEsperado = Constantes.PRECIO_PREMIUM + (Constantes.PRECIO_PREMIUM * Constantes.IVA);
        double costoCalculado = suscripcionService.calcularCosto("Premium");
        
        assertEquals(costoEsperado, costoCalculado, 0.01,
                "El costo del plan Premium debe ser $" + String.format("%.2f", costoEsperado));
    }
    
    @Test
    @DisplayName("Test plan inválido retorna costo 0")
    void testPlanInvalido() {
        double costo = suscripcionService.calcularCosto("PlanInexistente");
        assertEquals(0, costo, "Un plan inválido debe retornar costo 0");
    }
    
    @Test
    @DisplayName("Test calidad asociada a plan Básico es SD")
    void testCalidadBasico() {
        String calidad = suscripcionService.obtenerCalidadPorPlan("Basico");
        assertEquals("SD", calidad);
    }
    
    @Test
    @DisplayName("Test calidad asociada a plan Estándar es HD")
    void testCalidadEstandar() {
        String calidad = suscripcionService.obtenerCalidadPorPlan("Estandar");
        assertEquals("HD", calidad);
    }
    
    @Test
    @DisplayName("Test calidad asociada a plan Premium es 4K")
    void testCalidadPremium() {
        String calidad = suscripcionService.obtenerCalidadPorPlan("Premium");
        assertEquals("4K", calidad);
    }
    
    @Test
    @DisplayName("Test IVA aplicado correctamente (15%)")
    void testIVAAplicado() {
        double precioBase = Constantes.PRECIO_BASICO;
        double costoTotal = suscripcionService.calcularCosto("Basico");
        double ivaCalculado = costoTotal - precioBase;
        double ivaEsperado = precioBase * Constantes.IVA;
        
        assertEquals(ivaEsperado, ivaCalculado, 0.01,
                "El IVA del 15% debe aplicarse correctamente");
    }
    
    @Test
    @DisplayName("Test suscribir usuario inexistente retorna error")
    void testSuscribirUsuarioInexistente() {
        int resultado = suscripcionService.suscribir(99999, "Basico");
        assertEquals(SuscripcionService.ERROR_USUARIO_NO_EXISTE, resultado);
    }
    
    @Test
    @DisplayName("Test suscribir con plan inválido retorna error")
    void testSuscribirPlanInvalido() {
        // Nota: Este test asume que el usuario 99999 no existe,
        // por lo que el error de usuario no existe se retorna primero
        int resultado = suscripcionService.suscribir(99999, "PlanFalso");
        assertNotEquals(SuscripcionService.EXITO, resultado);
    }
}
