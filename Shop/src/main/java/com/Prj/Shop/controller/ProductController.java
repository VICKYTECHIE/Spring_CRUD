package com.Prj.Shop.controller;

import com.Prj.Shop.repository.ProductList;
import com.Prj.Shop.service.Products;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
public class ProductController {
    @Autowired
    private ProductList productList;

    @RequestMapping("/products")
    public List<Products>getproducts(){
        return productList.getProducts();
    }
    @RequestMapping("/id/{id}")
    public Products getById(@PathVariable int id){
        return productList.getById(id);
    }
    @PostMapping("/addproducts")
    public String addProducts(@RequestBody Products products){
        productList.addProducts(products);
        return "Products added 👍";
    }
    @PutMapping("/update")
    public String update(@RequestBody Products products){
        productList.update(products);
        return "Product Updated 👍";
    }
    @DeleteMapping("/delete/{pid}")
    public String delete(@PathVariable int pid){
        productList.delete(pid);
        return "Product Deleted 👍";
    }
}
