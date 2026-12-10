package com.vcube.customerportal.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.customerportal.Model.Customer;
import com.vcube.customerportal.Service.CustomerService;

@CrossOrigin(origins = "http://localhost:5174")
@RestController
@RequestMapping("/api/customers")
public class CustomerController {
	
	@Autowired
	CustomerService customerService;
	
	@GetMapping("/hello")
	String helloCustomer() {
		return "Welcome to my shop";
	}
	
	@PutMapping("/update/{id}")
	Customer updateCustomer(@RequestBody Customer c,@PathVariable Integer id) {
		return customerService.updateCustomerInfo(c,id);
	}
	
	@GetMapping("/getCustomer/{id}")
	Customer getCustomer(@PathVariable Integer id) {
	    return CustomerService.getCustomerById(id);
	}

	@GetMapping("/getCustomers")
	List<Customer>getCustomerList(){
		return customerService.getAllCustomerInfo();
	}
	
	@PostMapping("/createCus")
	Customer createCustomer(@RequestBody Customer c){
		return customerService.createCustomerInfo(c);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteCustomer(@PathVariable Integer id) {
		 customerService.deleteCustomerById(id);
		return "Customer deleted successfully";
	}
}
