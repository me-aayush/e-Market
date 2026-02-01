package com.project.shop.Service;

import com.project.shop.Repository.ProductRepo;
import com.project.shop.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {


    @Autowired
    ProductRepo repo;
   public List<Product> fetch()
    {
          return repo.findAll();
    }

    public Product add(Product product, MultipartFile imageFile) throws IOException {

       product.setImageName(imageFile.getOriginalFilename());
       product.setImageType(imageFile.getContentType());
       product.setImageData(imageFile.getBytes());

      return repo.save(product);
    }

    public Product getbyId(int id) {

       Product pro=(Product)repo.findById(id).get();
       return pro;
    }

    public Product updatepro(Product product, MultipartFile imageFile) throws IOException {

        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());


        return repo.save(product);
    }

    public void REMOVE(int id) {
       repo.deleteById(id);
    }

    public List<Product> getpro(String keyword) {

             return repo.searchProducts(keyword);
    }
}
