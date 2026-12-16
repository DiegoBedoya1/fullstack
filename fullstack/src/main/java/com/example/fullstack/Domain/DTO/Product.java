package com.example.fullstack.Domain.DTO;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    private Long id;

    @NotBlank(message = "el nombre es obligatorio")
    @Size( max = 155 ,message = "el nombre no puede sobrepasar de 155 caracteres")
    private String name;

    @NotBlank(message = "la categoria es obligatorio")
    @Size( max = 50 ,message = "la categoria no puede sobrepasar de 50 caracteres")
    private String category;

    @NotNull(message = "el precio es obligatorio")
    @DecimalMin(value = "0.0", message = "El precio no puede ser negativo")
    private BigDecimal price;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;
}
