package com.kibe.ecommerce.service;

import com.kibe.ecommerce.dto.ProductImageResponseDTO;
import com.kibe.ecommerce.model.Product;
import com.kibe.ecommerce.repo.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

@Slf4j
@Service
public class ProductService {
    private final ProductRepository repo;

    @Autowired
    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    };

    public Product getProductById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Product addNewProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImage(imageFile.getBytes());

        return repo.save(product);
    }

    public ProductImageResponseDTO getProductImageById(int id) {
        Product product = this.getProductById(id);
        if(product == null) {
            return null;
        }
        if (product.getImageType() == null ||
            product.getImageName() == null ||
            product.getImage() == null) {
            return null;
        }
      return new ProductImageResponseDTO(
              product.getId(),
              product.getImageName(),
              product.getImageType(),
              product.getImage()
      );
    }

    public Product updateProductById(int id, Product product, MultipartFile image) throws IOException {
        Product currentProduct = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product Not Found"));

        if(product.getName() != null) {
            currentProduct.setName(product.getName());
        }
        if(product.getDescription() != null) {
            currentProduct.setDescription(product.getDescription());
        }
        if(product.getBrand() != null) {
            currentProduct.setBrand(product.getBrand());
        }
        if(product.getPrice() != null) {
            currentProduct.setPrice(product.getPrice());
        }
        if(product.getCategory() != null) {
            currentProduct.setCategory(product.getCategory());
        }
        if(product.getReleaseDate() != null) {
            currentProduct.setReleaseDate(product.getReleaseDate());
        }
        if(product.getIsAvailable() != null) {
            currentProduct.setIsAvailable(product.getIsAvailable());
        }
        if(product.getQuantity() != null) {
            currentProduct.setQuantity(product.getQuantity());
        }

        if(image != null) {
            if(image.getOriginalFilename() != null && image.getContentType() != null) {
                currentProduct.setImage(image.getBytes());
                currentProduct.setImageName(image.getOriginalFilename());
                currentProduct.setImageType(image.getContentType());
            }
        }

        return repo.save(currentProduct);
    }

    public void deleteProductById(int id) {
       repo.deleteById(id);
    }
}
