package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Customer;
import com.example.demo.repositry.CustomerRepository;



//Service class-crrud operation
@Service

public class CutomerService {
	
	@Autowired
	public CustomerRepository customerrepo;


	
	//post data(inserting the data into table)
	
	public Customer addCustomer(Customer custo)
	{
		return customerrepo.save(custo);
	}
	//display
	public List<Customer> getCustomer()
	{
		return customerrepo.findAll();
	}
	
	//delete data
	public void deleteCustomer(int id)
	{
		customerrepo.deleteById(id);
	}
	//update
	
	public Customer updateCustomer(Customer custo) 
	{
		//update table customer name="janu" where id=1 -sql
		Integer id=custo.getId();//user input in postman
		Customer custo1=customerrepo.findById(id).get();//findById( table data in db)
		custo1.setName(custo.getName());
		return customerrepo.save(custo);
	}
}
