package com.curso.farmacia.service;

import com.curso.farmacia.model.ProductoRequestDto;
import com.curso.farmacia.persistence.ProductoRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductoServiceTest {

    @Test
    void calcularPrecioFinal_aplicaIva() {
        ProductoRepository repo = mock(ProductoRepository.class);
        ProductoService service = new ProductoService(repo);

        double total = service.calcularPrecioFinal(100.0, 0.10);
        assertEquals(110.0, total, 0.0001);
    }

    @Test
    void obtener_devuelveDtoTransformado() throws Exception {
        ProductoRepository repo = mock(ProductoRepository.class);
        ProductoService service = new ProductoService(repo);

        ProductoRequestDto dto = new ProductoRequestDto();
        dto.nombre = "Ibuprofeno 600mg";
        dto.precioBase = 3.50;
        dto.tipoIva = 0.10;
        dto.stock = 25;
        dto.requiereReceta = false;

        when(repo.findByCodigo("IBU600")).thenReturn(dto);

        var out = service.obtener("IBU600");
        assertNotNull(out);
        assertEquals("IBU600", out.codigo);
        assertEquals("Ibuprofeno 600mg", out.nombre);
        assertEquals("10%", out.iva);
        assertEquals(3.85, out.precioFinal, 0.0001);

        verify(repo, times(1)).findByCodigo("IBU600");
        verifyNoMoreInteractions(repo);
    }
}