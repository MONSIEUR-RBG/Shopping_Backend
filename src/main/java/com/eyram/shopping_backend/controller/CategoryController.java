package com.eyram.shopping_backend.controller;

import com.eyram.shopping_backend.exception.AlreadyExistsException;
import com.eyram.shopping_backend.exception.ResourceNotFoundException;
import com.eyram.shopping_backend.model.Category;
import com.eyram.shopping_backend.response.ApiResponse;
import com.eyram.shopping_backend.service.category.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.*;

@RequiredArgsConstructor
@RestController
@RequestMapping(path = "${api.prefix}/categories")

public class CategoryController {

    private  final CategoryService categoryService;

    //Récupérer toutes les catégories
    @GetMapping("/all")
    public ResponseEntity<ApiResponse> getAllCategories (){
        try{
            List<Category> categories = categoryService.getAllCategories();
            return ResponseEntity.ok(new ApiResponse("Found ", categories));
        }catch (Exception e ){
            return  ResponseEntity.status(INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse("Error", INTERNAL_SERVER_ERROR));
        }
    }
//Ajouter une catégorie
    @PostMapping(path = "/add")
    public ResponseEntity<ApiResponse> addCategory (
            @RequestBody Category categoryName
    ){
        try {
            Category categoryFind = categoryService.addCategory(categoryName);
            return  ResponseEntity.ok( new ApiResponse("Success", categoryFind));
        } catch (AlreadyExistsException e) {
            return  ResponseEntity.status(CONFLICT)
                    .body(new ApiResponse(e.getMessage(), null));
        }
    }

    //Récupérer une catégorie en se basant sur son Id
    @GetMapping(path = "/category/{id}/category")
    public  ResponseEntity<ApiResponse> getCategoryById (@PathVariable Long id ){

        try {
            Category  category = categoryService.getCategoryById(id);
            return ResponseEntity.ok(new ApiResponse("Found", category));
        } catch (ResourceNotFoundException e) {
           return  ResponseEntity.status(NOT_FOUND)
                   .body(new ApiResponse(e.getMessage(), null ));
        }
    }
    //Recupérer une Catégorie en se basant sur son nom
    @GetMapping(path = "/{name}/category")
    public  ResponseEntity<ApiResponse> getCategoryByName (@PathVariable String  name ){

        try {
            Category  category = categoryService.getCategoryByName(name);
            return ResponseEntity.ok(new ApiResponse("Found", category));
        } catch (ResourceNotFoundException e) {
           return  ResponseEntity.status(NOT_FOUND)
                   .body(new ApiResponse(e.getMessage(), null ));
        }
    }
    //Supprimer une catégorie de la base de donnée
    @DeleteMapping(path = "/category/{id}/delete")
    public  ResponseEntity<ApiResponse> deleteCategory (@PathVariable Long id ){

        try { categoryService.deleteCategory(id);
            return ResponseEntity.ok(new ApiResponse("Found", null));
        } catch (ResourceNotFoundException e) {
           return  ResponseEntity.status(NOT_FOUND)
                   .body(new ApiResponse(e.getMessage(), null ));
        }
    }
    //Mettre à jour une catégorie
    @PutMapping(path = "/category/{id}/update")
    public ResponseEntity<ApiResponse> updateCategory (
            @PathVariable Long id, @RequestBody Category category
    ){
       try{
           Category updateCategory = categoryService.updateCategory(category, id);
           return  ResponseEntity.ok(new ApiResponse("Update Success", updateCategory));
       }
       catch (ResourceNotFoundException e) {
         return ResponseEntity.status(NOT_FOUND)
                 .body(new ApiResponse(e.getMessage(), null));
       }
    }
}
