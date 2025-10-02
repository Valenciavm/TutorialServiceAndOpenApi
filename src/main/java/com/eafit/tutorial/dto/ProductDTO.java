package com.eafit.tutorial.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.cglib.core.Local;


@Schema(description = "Data Transfer Object for Product")

public class ProductDTO {

    @Schema(description = "ID unico del producto", example = "1")
    private Long id;

    @Schema(description =  "Nombre del producto", example = "Laptop Gaming")
    private String name;

    @Schema(description = "Descripción del producto", example = "Laptop para gaming con RTX 4070")
    private String description;

    @Schema(description = "Precio del producto", example = "2999.99")
    private BigDecimal price;

    @Schema(description = "Categoría del producto", example = "Electrónica")
    private String category;

    @Schema(description = "Cantidad en stoc", example = "15")
    private Integer stock;

    @Schema(description = "Estado del producto", example = "true")
    private Boolean active;

    @Schema(description = "Fecha de creación del producto", example = "2023-10-01T12:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    @Schema(description = "Fecha de última actualización del producto", example = "2023-10-05T15:30:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;

    //Constructores
    public ProductDTO() {
    }

    public ProductDTO(Long id, String name, String description, BigDecimal price, String category, Boolean active, Integer stock, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.stock = stock;
        this.active = active;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    //Getters y Setters
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getDescription() {return description;}
    public void setDescription(String description) {this.description = description;}

    public BigDecimal getPrice() {return price;}
    public void setPrice(BigDecimal price) {this.price = price;}

    public String getCategory() {return category;}
    public void setCategory(String category) {this.category = category;}

    public Integer getStock() {return stock;}
    public void setStock(Integer stock) {this.stock = stock;}

    public Boolean getActive() {return active;}
    public void setActive(Boolean active) {this.active = active;}

    public LocalDateTime getCreatedAt() {return createdAt;}
    public void setCreatedAt(LocalDateTime createdAt) {this.createdAt = createdAt;}

    public LocalDateTime getUpdatedAt() {return updatedAt;}
    public void setUpdatedAt(LocalDateTime updatedAt) {this.updatedAt = updatedAt;}
}
