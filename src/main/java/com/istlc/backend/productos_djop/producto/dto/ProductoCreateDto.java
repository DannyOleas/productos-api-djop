package com.istlc.backend.productos_djop.producto.dto;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.util.List;

@Data
public class ProductoCreateDto {
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private String descripcion;

    @Positive(message = "El precio debe ser mayor a 0")
    private Double precio;

    @NotNull(message = "El estado activo es obligatorio")
    private Boolean activo;

    private List<String> categorias; // Recibe nombres, ej: ["Tecnología", "Oferta"]
}