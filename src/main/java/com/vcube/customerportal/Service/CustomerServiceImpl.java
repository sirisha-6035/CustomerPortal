package com.vcube.customerportal.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.vcube.customerportal.Model.Customer;
import com.vcube.customerportal.Repo.CustomerRepo;


//How to do
@Service
public class CustomerServiceImpl implements CustomerService{
	
	@Autowired
	CustomerRepo customerRepo;

	@Override
	public Customer createCustomerInfo(Customer c) {
		// TODO Auto-generated method stub
		return customerRepo.save(c);
	}

	@Override
	public List<Customer> getAllCustomerInfo() {
		// TODO Auto-generated method stub
		return customerRepo.findAll();
	}

	public Optional<Customer> getCustomerById(@PathVariable Integer id) {
		// TODO Auto-generated method stub
		return customerRepo.findById(id);
	}

	@Override
	public Customer updateCustomerInfo(Customer c) {
		// TODO Auto-generated method stub
		return customerRepo.save(c);
	}

	@Override
	public Customer deleteCustomerById(Integer id) {
		Optional<Customer> optionalCustomer =
                customerRepo.findById(id);

        if (optionalCustomer.isPresent()) {
            Customer customer = optionalCustomer.get();
            customerRepo.deleteById(id);
            return customer;
        }
        throw new RuntimeException("Customer not found with ID: " + id);
	}

	@Override
	public Customer updateCustomerInfo(Customer c, Integer id) {
		// TODO Auto-generated method stub
		Optional<Customer> optionalCustomer = customerRepo.findById(id);

        if (optionalCustomer.isPresent()) {
            Customer existingCustomer = optionalCustomer.get();
            existingCustomer.setFname(c.getFname());
            existingCustomer.setLname(c.getLname());
            existingCustomer.setEmail(c.getEmail());
            existingCustomer.setAge(c.getAge());
            existingCustomer.setPhoneno(c.getPhoneno());
            existingCustomer.setCity(c.getCity());
            existingCustomer.setState(c.getState());

            return customerRepo.save(existingCustomer);
        }
		return null;
	}

	@Override
	public Customer getCustomerById() {
		// TODO Auto-generated method stub
		return null;
	}

}
