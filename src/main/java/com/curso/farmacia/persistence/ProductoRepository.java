package com.curso.farmacia.persistence;

import com.curso.farmacia.model.ProductoRequestDto;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.PreparedStatement;

@Repository
public class ProductoRepository {

  private final DataSource ds;

  public ProductoRepository(DataSource ds) {
    this.ds = ds;
  }

  public void upsert(String codigo, ProductoRequestDto dto) throws Exception {
    try (var c = ds.getConnection();
         PreparedStatement ps = c.prepareStatement("""
           MERGE INTO productos (codigo, nombre, precio_base, tipo_iva, stock, requiere_receta)
           KEY (codigo)
           VALUES (?, ?, ?, ?, ?, ?)
         """)) {
      ps.setString(1, codigo);
      ps.setString(2, dto.nombre);
      ps.setDouble(3, dto.precioBase);
      ps.setDouble(4, dto.tipoIva);
      ps.setInt(5, dto.stock);
      ps.setBoolean(6, dto.requiereReceta);
      ps.executeUpdate();
    }
  }

  public ProductoRequestDto findByCodigo(String codigo) throws Exception {
    try (var c = ds.getConnection();
         PreparedStatement ps = c.prepareStatement("""
           SELECT nombre, precio_base, tipo_iva, stock, requiere_receta
           FROM productos
           WHERE codigo = ?
         """)) {
      ps.setString(1, codigo);
      try (var rs = ps.executeQuery()) {
        if (!rs.next()) return null;
        ProductoRequestDto dto = new ProductoRequestDto();
        dto.nombre = rs.getString("nombre");
        dto.precioBase = rs.getDouble("precio_base");
        dto.tipoIva = rs.getDouble("tipo_iva");
        dto.stock = rs.getInt("stock");
        dto.requiereReceta = rs.getBoolean("requiere_receta");
        return dto;
      }
    }
  }
}
