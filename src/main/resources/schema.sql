CREATE TABLE IF NOT EXISTS productos (
  codigo VARCHAR(40) PRIMARY KEY,
  nombre VARCHAR(200) NOT NULL,
  precio_base DOUBLE NOT NULL,
  tipo_iva DOUBLE NOT NULL,
  stock INT NOT NULL,
  requiere_receta BOOLEAN NOT NULL
);
