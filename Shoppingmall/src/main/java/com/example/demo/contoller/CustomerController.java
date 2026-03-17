package com.example.demo.contoller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Customer;
import com.example.demo.service.CutomerService;

@RestController
public class CustomerController {
	
	@Autowired
	CutomerService custoser;
	
	@PostMapping("/addcusto")
	public Customer regCustomer(@RequestBody Customer custo)
	{
		return custoser.addCustomer(custo);
	}
	@GetMapping("/getcusto")
	public List<Customer> getCustomer(){
		
		return custoser.getCustomer();
	}
	@DeleteMapping("/deleteCustomer/{id}")
	public void deleteCusto(@PathVariable Integer id) {
		custoser.deleteCustomer(id);
	}
	
	@PutMapping("/UpdateCustomer")
	public Customer updateCustomer(@RequestBody Customer custo)
	{
		return custoser.updateCustomer(custo);
	}
}
	
