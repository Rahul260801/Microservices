package com.example.product_service.service;

import com.example.product_service.dto.ProductRequestDto;
import com.example.product_service.dto.ProductResponseDto;
import com.example.product_service.entity.Product;
import com.example.product_service.exception.DuplicateProductSkuException;
import com.example.product_service.exception.ProductNotFound;
import com.example.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {
    public final ProductRepository productRepository;
    @Transactional
    public ProductResponseDto createProduct(ProductRequestDto requestDto){
        String sku = normalize(requestDto.sku());
        if (productRepository.existsByStockKeepingUnit(sku)){
            throw new DuplicateProductSkuException("product with sku already exists");
        }

        Product product = new Product();
        product.setName(requestDto.name().trim());
        product.setStockKeepingUnit(sku);
        product.setPrice(requestDto.price());
        product.setDescription(requestDto.description());
        product.setStockQuantity(requestDto.stockQuantity());
        Product saveProduct = productRepository.save(product);
        return mapToResponse(saveProduct);
    }
    public List<ProductResponseDto> getAll(){
        return productRepository.findAll().stream().map(this::mapToResponse).toList();
    }
    public ProductResponseDto getById(Long id){
        Product product = productRepository.findById(id).orElseThrow(()-> new ProductNotFound("product not found with id"));
        return mapToResponse(product);
    }
    @Transactional
    public ProductResponseDto updateProduct(Long id,ProductRequestDto requestDto){
        Product product = productRepository.findById(id).orElseThrow(()-> new ProductNotFound("product not found with id"));
        String sku = normalize(requestDto.sku());
        if (productRepository.existsByStockKeepingUnitAndIdNot(sku,id)){
            throw new DuplicateProductSkuException("product with sku already exists");
        }
        product.setName(requestDto.name().trim());
        product.setDescription(requestDto.description());
        product.setPrice(requestDto.price());
        product.setStockQuantity(requestDto.stockQuantity());
        product.setStockKeepingUnit(requestDto.sku());
        Product updatedProduct = productRepository.save(product);
        return mapToResponse(updatedProduct);
    }
    @Transactional
    public void deleteProduct(Long id){
        Product product = productRepository.findById(id).orElseThrow(()-> new ProductNotFound("product not found with id"));
        productRepository.delete(product);
    }
    private String normalize(String sku){
        return sku.trim().toUpperCase(Locale.ROOT);
    }

    private ProductResponseDto mapToResponse(Product product){
        return new ProductResponseDto(
                product.getId(),product.getName(),product.getStockKeepingUnit(),product.getDescription(),product.getPrice(),product.getStockQuantity()
        );
    }
}
