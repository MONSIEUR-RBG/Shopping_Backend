package com.eyram.shopping_backend.controller;

import com.eyram.shopping_backend.model.Product;
import com.eyram.shopping_backend.request.AddProductRequest;
import com.eyram.shopping_backend.request.ProductUpdateRequest;
import com.eyram.shopping_backend.response.ApiResponse;
import com.eyram.shopping_backend.service.product.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@RequiredArgsConstructor
@RestController
@RequestMapping(path = "${api.prefix}/products")
public class ProductController {
    private  final ProductService productService;
    
    //Récupérer touts les produits 
  @GetMapping(path = "/all")
    public ResponseEntity<ApiResponse> getAllProducts(){
     List<Product>  products = productService.getAllProducts();
        return  ResponseEntity.ok(new ApiResponse("Success" , products));

    }
    //Récupérer un produit en se basant sur son Id
    @GetMapping(path = "/product/{producId}/product")
    public ResponseEntity<ApiResponse> getProductById (@PathVariable Long producId){
        try {
            Product product = productService.getProductById(producId);
            return ResponseEntity.ok(new ApiResponse("Success", product));
        } catch (Exception e) {
            return  ResponseEntity.status(NOT_FOUND)
                    .body(new ApiResponse(e.getMessage(), null));
        }
    }

 //Ajouter un produit à la base de donnée
    @PostMapping(path = "/add")
    public  ResponseEntity<ApiResponse> addProduct (@RequestBody AddProductRequest product){
        try {
            Product theProduct = productService.addProduct(product);
            return ResponseEntity.ok(new ApiResponse("Success", theProduct));
        } catch (Exception e) {
           return ResponseEntity
                   .status(INTERNAL_SERVER_ERROR)
                   .body(new ApiResponse(e.getMessage(), null));
        }
  }
  //EndPoint pour mettre a jour un produit donné
  @PutMapping(path = "/product/{productId}/update")
  public  ResponseEntity<ApiResponse> updateProduct (@RequestBody ProductUpdateRequest request,
                                                     @PathVariable Long productId) {
      try {
          Product product = productService.updateProduct(productId, request);
          return ResponseEntity.ok(new ApiResponse("Update product Success!", product));
      } catch (Exception e) {
          return ResponseEntity.status(NOT_FOUND)
                  .body(new ApiResponse(e.getMessage(), null));
      }
  }
  //EndPoint pour supprimer un produit de la base de donnée 
    @DeleteMapping(path = "/product/{productId}/delete")
    public ResponseEntity<ApiResponse> deleteProduct (@PathVariable Long productId){
      try {
          productService.deleteProductById(productId);
          return ResponseEntity.ok(new ApiResponse("Delete successful!", productId));
      } catch (Exception e ) {
          return ResponseEntity.status(NOT_FOUND)
                  .body(new ApiResponse(e.getMessage(),null));
      }
  }
  
  //Récpérer un produit en se basant sur sa catégorie et sa marque 
  @GetMapping(path = "/products/by/category-and-brand")
public ResponseEntity<ApiResponse> getProductByCategoryAndBrand( @PathVariable String brand,
                                                             @PathVariable String category)
{
    try {
        List<Product> products = productService.getProductsByCategoryAndBrand(brand, category);
        if (products.isEmpty()) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse("No products Found", null));

        }
        return ResponseEntity.ok(new ApiResponse("Success!", products));
    } catch (Exception e) {
        return ResponseEntity.status(INTERNAL_SERVER_ERROR)
                .body(new ApiResponse(e.getMessage(), null));
    }

}
//Récupérer un produit en se basant sur sa marque et son nom 
    @GetMapping(path = "/products/by/brand-and-name")
    public ResponseEntity<ApiResponse> getProductByBrandAndName( @RequestParam String brand,
                                                                 @RequestParam String productName) {

        try {
            List<Product> products = productService.getProductByBrandAndName(brand, productName);
            if (products.isEmpty()) {
                return ResponseEntity.status(NOT_FOUND).body(new ApiResponse("No products Found", null));
            }
            return ResponseEntity.ok(new ApiResponse("Success!", products));
        } catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse(e.getMessage(), null));
        }
  }

 //Récupérer le Produit en se basant sur son nom
        @GetMapping(path = "/products/{name}}/products")
        public ResponseEntity<ApiResponse> getProductByName (@PathVariable String productName){
            try {
                List<Product> products = productService.getProductsByName(productName);
                if (products.isEmpty()) {
                    return ResponseEntity.status(NOT_FOUND).body(new ApiResponse("No products Found", null));
                }
                return ResponseEntity.ok(new ApiResponse("Success!", products));
            } catch (Exception e) {
                return ResponseEntity.status(INTERNAL_SERVER_ERROR)
                        .body(new ApiResponse(e.getMessage(), null));
            } 
  }
//Trouver le Produit en se basant sur sa marque
        @GetMapping(path = "/products/by-brand")
        public ResponseEntity<ApiResponse> findProductByBrand (@PathVariable String brand){
            try {
                List<Product> products = productService.getProductsByBrand(brand);
                if (products.isEmpty()) {
                    return ResponseEntity.status(NOT_FOUND).body(new ApiResponse("No products Found", null));
                }
                return ResponseEntity.ok(new ApiResponse("Success!", products));
            } catch (Exception e) {
                return ResponseEntity.status(INTERNAL_SERVER_ERROR)
                        .body(new ApiResponse(e.getMessage(), null));
            }

  }
  //Trouver touts les produits d'une categorie
        @GetMapping(path = "/products/{category}/all/products}")
        public ResponseEntity<ApiResponse> findProductByCategory(@PathVariable String category){
            try {
                List<Product> products = productService.getProductsByCategory(category);
                if (products.isEmpty()) {
                    return ResponseEntity.status(NOT_FOUND).body(new ApiResponse("No products Found", null));
                }
                return ResponseEntity.ok(new ApiResponse("Success!", products));
            } catch (Exception e) {
                return ResponseEntity.status(INTERNAL_SERVER_ERROR)
                        .body(new ApiResponse(e.getMessage(), null));
            }
  }
  //Counter les produits en se basant sur leur marque et leur noms
  @GetMapping(path="/product/count/by-brand/and-name")
  public ResponseEntity<ApiResponse> countProductsByBrandAndName(
          @PathVariable String brand,
          @PathVariable String name
  ){
      try {
          Long products = productService.countProductsByBrandAndName(brand, name);
          return ResponseEntity.ok(new ApiResponse("Product count", products));
      } catch (Exception e) {
         return ResponseEntity.ok(new ApiResponse(e.getMessage(), null));
      }
  }
  
    }
