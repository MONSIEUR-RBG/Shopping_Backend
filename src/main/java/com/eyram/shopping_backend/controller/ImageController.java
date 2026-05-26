package com.eyram.shopping_backend.controller;

import com.eyram.shopping_backend.dto.ImageDto;
import com.eyram.shopping_backend.response.ApiResponse;
import com.eyram.shopping_backend.service.image.ImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping(path = "${api.prefix}/images")
public class ImageController {

    private final ImageService imageService;

    //endpoint pour enrégistrer une image
    @PostMapping
    public ResponseEntity<ApiResponse> saveImages(
            @RequestParam List<MultipartFile> files  ,
            @RequestParam Long productId
            ){
        try {
            List<ImageDto> imageDtos= imageService.saveImages(files , productId);
            return ResponseEntity.ok(new ApiResponse( "upload sucess !" , imageDtos));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse("Upload failed!", e.getMessage()));
        }
    }
}
