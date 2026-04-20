package com.kibe.ecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductImageResponseDTO {
    private Integer id;
    private String imageName;
    private String imageType;
    private byte[] image;
}
