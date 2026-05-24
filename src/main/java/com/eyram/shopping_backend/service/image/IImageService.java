package com.eyram.shopping_backend.service.image;

import com.eyram.shopping_backend.model.Image;
import org.springframework.web.multipart.MultipartFile;

public interface IImageService {
    Image getImageById(Long id);
    void deleteImageById();
    Image saveImage(MultipartFile file, Long productId);
    void updateImage(MultipartFile file , Long imageId);
}
