package com.wipro.product.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.product.dto.response.CouponClient;
import com.wipro.product.entity.Product;
import com.wipro.product.service.ProductService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;


@RequestMapping("/api/v1/products")
@RestController
public class ProductController {
private ProductService productService;
@Autowired
private CouponClient couponClient;
public ProductController(@Autowired ProductService productService) {
	this.productService=productService;
}


@PostMapping
public Product saveProduct(@RequestBody Product product) {
	return productService.saveProduct(product);
}
@GetMapping("{pid}")
public Product findProductById(@PathVariable("pid") int id) {
	return productService.findProductById(id);
}
@CircuitBreaker(name="product-app", fallbackMethod="handleError")
@GetMapping("{pid}/{couponcode}")
public Product findProductByCoupon(@PathVariable("pid") int id,@PathVariable("couponcode") String couponCode) {
	Product product= productService.findProductById(id);
	int discount=couponClient.findCouponById(couponCode).getDiscount();
	product.setPrice(product.getPrice()-discount);
	return product;
}
public Product handleError(int id, String couponCode, Throwable exception) {
	System.out.println("Coupon service is down");
	Product product=new Product();
	product.setProductName("Bag");
	product.setPrice(2500);
	product.setQuantity(2);
	return product;
}
/*@GetMapping("/firstname")
public Employee findByFirstName(@RequestParam String firstName) {
	return productService.findByFirstName(firstName);
}
@GetMapping("/firstName/lastName")
public Employee findByEmployeeFirstNameAndLastName(@RequestParam String firstName, @RequestParam String lastName) {
	return productService.findByEmployeeFirstNameAndLastName(firstName, lastName);
}
@GetMapping
public List<Employee> findAllEmployee(){
	return productService.findAllEmployee();
}*/
}
