package com.eyram.shopping_backend.service.image;

import com.eyram.shopping_backend.model.Image;
import org.springframework.web.multipart.MultipartFile;

public class ImageService implements  IImageService{
    @Override
    public Image getImageById(Long id) {
        return null;
    }
    @Override
    public void deleteImageById() {
    }
    @Override
    public Image saveImage(MultipartFile file, Long productId) {
        return null;
    }

    @Override
    public void updateImage(MultipartFile file, Long imageId) {

    }
}
