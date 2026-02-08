package com.istlc.backend.productos_djop.producto.controller;

import com.istlc.backend.productos_djop.producto.dto.ProductoCreateDto;
import com.istlc.backend.productos_djop.producto.entity.Producto;
import com.istlc.backend.productos_djop.producto.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    @Autowired private ProductoService servicio;

    @PostMapping
    public ResponseEntity<Producto> crear(@Valid @RequestBody ProductoCreateDto dto) {
        return new ResponseEntity<>(servicio.crear(dto), HttpStatus.CREATED);
    }
}