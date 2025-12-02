package com.example.day.Repository;



import org.springframework.data.repository.CrudRepository;

import com.example.day.Models.ProductModel;

public interface ProductRepository extends CrudRepository<ProductModel,Integer> {

}