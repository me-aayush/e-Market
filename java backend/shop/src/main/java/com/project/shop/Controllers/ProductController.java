package com.project.shop.Controllers;

import com.project.shop.Repository.ProductRepo;
import com.project.shop.Service.ProductService;
import com.project.shop.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {

    @Autowired
    ProductService service;

    @GetMapping("/products")
    public List<Product> getProduct() {
        return service.fetch();
    }

    @GetMapping("/product/{id}")
    public Product mypro(@PathVariable int id) {
        Product pro = service.getbyId(id);

        return pro;

    }



    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile) {
        Product savedProduct = null;
        try {
            savedProduct = service.add(product, imageFile);
            return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }


    }
    @GetMapping("/product/{id}/image")
    public byte[] getImageByProductId(@PathVariable int id)
    {
        return service.getbyId(id).getImageData();
    }
    @PutMapping("/product/{id}")
    public String updating(@PathVariable int id,@RequestPart Product product, @RequestPart MultipartFile imageFile) throws IOException {
        service.add(product,imageFile);
        return "updated";
    }
    @DeleteMapping("/product/{id}")
    public String deleting(@PathVariable int id)  {
        service.REMOVE(id);
        return "deleted";
    }

    @GetMapping("products/search")
    public  ResponseEntity<List<Product>> getpro(@RequestParam String keyword)
    {
        List<Product> list=service.getpro(keyword);

        return new ResponseEntity<>(list,HttpStatus.OK);
    }

}





