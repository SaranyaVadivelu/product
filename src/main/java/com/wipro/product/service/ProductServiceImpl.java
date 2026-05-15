package com.wipro.product.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.product.entity.Product;
import com.wipro.product.exception.ProductIdNotFoundException;
import com.wipro.product.repository.ProductRepository;

import jakarta.transaction.Transactional;

@Service
public class ProductServiceImpl implements ProductService{
private ProductRepository productRepository;
public ProductServiceImpl(@Autowired ProductRepository productRepository) {
	this.productRepository = productRepository;
}
@Transactional
@Override
public Product saveProduct(Product product) {
	return productRepository.save(product);
}
@Override
public Product findProductById(int id) throws ProductIdNotFoundException{
	Optional<Product> optionalContainer=productRepository.findById(id);
	if(optionalContainer.isPresent())
	return optionalContainer.get();
	else
		throw new ProductIdNotFoundException(id);
}
@Override
public List<Product> findAllProduct() {
	return productRepository.findAll();
}
/*@Override
public Employee findByFirstName(String firstName){ 
	return employeeRepository.findByFirstName(firstName);
}
@Override
public Employee findByEmployeeFirstNameAndLastName(String firstName, String lastName){ 
	return employeeRepository.findByEmployeeFirstNameAndLastName(firstName, lastName);
}*/
}