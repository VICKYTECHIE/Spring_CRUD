package com.Prj.Shop.repository;

import com.Prj.Shop.service.Products;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class ProductList {
    List<Products> products = new ArrayList<>(Arrays.asList(new Products(101,"iphone",45000),
            new Products(102,"cam",60000)));

    public List<Products>getProducts(){
        return products;
    }

    public Products getById(int prodId){
        return products.stream().filter(i->i.getId()==prodId).findFirst().get();
    }

    public void addProducts(Products products1){
        products.add(products1);
    }

    public void update(Products upprod){
        int ind=0;
        for(int i=0;i<products.size();i++){
            if(products.get(i).getId()==upprod.getId())
                ind=i;
        }
        products.set(ind,upprod);
    }

    public void delete(int pid){
        int ind=0;
        for(int i=0;i<products.size();i++){
            if(products.get(i).getId()==pid)
                ind=i;
        }
        products.remove(ind);

    }
}
