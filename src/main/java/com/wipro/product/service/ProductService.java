package com.wipro.product.service;

import java.util.List;

import com.wipro.product.entity.Product;

public interface ProductService {
	public Product saveProduct(Product product);
	public Product findProductById(int id);
	public List<Product> findAllProduct();
	/*public Employee findByFirstName(String firstName);
	public Employee findByEmployeeFirstNameAndLastName(String firstName, String lastName);*/
}
