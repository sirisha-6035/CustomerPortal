package com.vcube.customerportal.Service;

import java.util.List;

import com.vcube.customerportal.Model.Customer;

//what to do
public interface CustomerService{
	
	///create the data into database
	public abstract Customer createCustomerInfo(Customer c);
	
	//get all customers Info
	public abstract List<Customer> getAllCustomerInfo();
	
	//get one customer info based on id
	public abstract Customer getCustomerById();
	
	//update customer info
	Customer updateCustomerInfo(Customer c);
	
	//delete customer based on id
	Customer deleteCustomerById(Integer id);

	public static Customer getCustomerById(Integer id) {
		
		return getCustomerById(id);
	}

	public abstract Customer updateCustomerInfo(Customer c, Integer id);
	
}