package com.eyram.shopping_backend.service.image;

import com.eyram.shopping_backend.dto.ImageDto;
import com.eyram.shopping_backend.exception.ResourceNotFoundException;
import com.eyram.shopping_backend.model.Image;
import com.eyram.shopping_backend.model.Product;
import com.eyram.shopping_backend.repository.ImageRepository;
import com.eyram.shopping_backend.service.product.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.sql.rowset.serial.SerialBlob;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ImageService implements  IImageService{

    private final ImageRepository imageRepository;
    private final ProductService productService;

    @Override
    public Image getImageById(Long id) {
        return imageRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("No image found with id  +id"));
    }
    @Override
    public void deleteImageById(Long id ) {
        imageRepository.findById(id)
                .ifPresentOrElse(imageRepository::delete,()-> {
                 throw new ResourceNotFoundException("Image not found !");
                });
    }
    @Override
    public List<ImageDto> saveImages(List<MultipartFile> files, Long productId) {
        //Récupérer un produit depuis la base de donnée
        Product product= productService.getProductById(productId);

        List<ImageDto> savedImageDto = new ArrayList<>();
        for(MultipartFile file : files){
            try {
                Image image = new Image();
                image.setFileName(file.getOriginalFilename());
                image.setFileType(file.getContentType());
                image.setImage(new SerialBlob(file.getBytes()));
                image.setProduct(product);

                //Construire une Url à partir de laquelle on peut télécharger notre image
                String buildDownloadUrl= "/api/v1/images/download/";
                String downloadUrl = buildDownloadUrl+image.getId();

                //Mettre a jour l'url de téléchargement pour une image
                image.setDownloadUrl(downloadUrl);
                Image savedImage = imageRepository.save(image);

                //Mettre a jour l'url de téléchargement pour l'image actuelle
                savedImage.setDownloadUrl(buildDownloadUrl+savedImage.getId());
                imageRepository.save(savedImage);

                //Mettre a jour le dto et l'ajouter à la liste d'images existantes
                ImageDto  imageDto= new ImageDto();
                imageDto.setImageId(savedImage.getId());
                imageDto.setImageName(savedImage.getFileName());
                imageDto.setDownloadUrl(savedImage.getDownloadUrl());
                savedImageDto.add(imageDto);


            } catch (SQLException | IOException e) {
                throw new RuntimeException(e.getMessage());
            }
        }
        return savedImageDto;
    }
    @Override
    public void updateImage(MultipartFile file, Long imageId) {
      //Recupérer l'image depuis la base de donnée
Image image= getImageById(imageId);
        try {
            //Mettre a jour son nom et son attribut image
            image.setFileName(file.getOriginalFilename());
            image.setImage(new SerialBlob(file.getBytes()));
        } catch (IOException | SQLException  e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
