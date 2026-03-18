package com.curso.farmacia.controller;

import com.curso.farmacia.model.ProductoRequestDto;
import com.curso.farmacia.service.ProductoService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.curso.farmacia.model.ProductoResponseDto;
import org.springframework.http.ResponseEntity;
import com.miempresa.proyecto-LIBreria.Potencia;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

  private final ProductoService service;

  public ProductoController(ProductoService service) {
    this.service = service;
  }

  @PutMapping("/{codigo}")
  public void put(@PathVariable String codigo, @Valid @RequestBody ProductoRequestDto dto) throws Exception {
      service.registrar(codigo, dto);
  }
  
  @GetMapping("/{codigo}")
  public ResponseEntity<ProductoResponseDto> get(@PathVariable String codigo) throws Exception {
      var out = service.obtener(codigo);
      if (out == null) return ResponseEntity.notFound().build();
      return ResponseEntity.ok(out);
  }
  
 // Endpoint para probar la librería externa
@GetMapping("/potencia")
public void put( @RequestBody int a, int b) {
	calculadoraService.potencia.calcularPotencia(a, b);
}

}