package com.istlc.backend.productos_djop.producto.service;

import com.istlc.backend.productos_djop.producto.dto.ProductoCreateDto;
import com.istlc.backend.productos_djop.producto.entity.Producto;
import com.istlc.backend.productos_djop.producto.repository.ProductoRepository;
import com.istlc.backend.productos_djop.categoria.entity.Categoria;
import com.istlc.backend.productos_djop.categoria.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {
    @Autowired private ProductoRepository productoRepo;
    @Autowired private CategoriaRepository categoriaRepo;

    public Producto crear(ProductoCreateDto dto) {
        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setActivo(dto.getActivo());

        List<Categoria> categoriasFinales = new ArrayList<>();
        if (dto.getCategorias() != null) {
            for (String nombreCat : dto.getCategorias()) {
                // Busca la categoría, si no existe, la crea (Requisito clave)
                Categoria cat = categoriaRepo.findByNombre(nombreCat)
                        .orElseGet(() -> {
                            Categoria nueva = new Categoria();
                            nueva.setNombre(nombreCat);
                            return categoriaRepo.save(nueva);
                        });
                categoriasFinales.add(cat);
            }
        }
        producto.setCategorias(categoriasFinales);
        return productoRepo.save(producto);
    }
}