package com.istlc.backend.productos_djop.producto.repository;
import com.istlc.backend.productos_djop.producto.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}