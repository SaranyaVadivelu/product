package com.wipro.product.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.wipro.customer.Customer;

@Configuration
public class SpringConfig {
@Bean("customer")
Customer getCustomer() {
	return new Customer();
}
}
