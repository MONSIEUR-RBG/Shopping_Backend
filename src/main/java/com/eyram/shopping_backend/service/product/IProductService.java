package com.eyram.shopping_backend.service.product;

import com.eyram.shopping_backend.model.Product;
import com.eyram.shopping_backend.request.AddProductRequest;
import com.eyram.shopping_backend.request.ProductUpdateRequest;

import java.util.List;

public interface IProductService {
    Product addProduct(AddProductRequest product);
   Product getProductById(Long id);
   void deleteProductById(Long id);
   Product updateProduct(Long productId, ProductUpdateRequest request);
    List<Product> getAllProducts();

    List<Product> getProductsByCategory(String category);
    List<Product> getProductsByBrand(String brand);
    List<Product> getProductsByCategoryAndBrand(String category, String brand);
    List<Product> getProductsByName (String name);
    List<Product> getProductByBrandAndName(String brand, String name);
    Long countProductsByBrandAndName(String brand, String name);

}
