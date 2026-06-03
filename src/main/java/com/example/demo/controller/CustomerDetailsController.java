package com.example.demo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.demo.model.CustomerDetails;


@RestController
@RequestMapping("details")
public class CustomerDetailsController {
	
	@Autowired
	private RestTemplate restTemplate;
	
	@GetMapping("customerListData")
	public List<CustomerDetails> getCustomerList() {
		ResponseEntity<List<CustomerDetails>> response = null;
		String url = "http://localhost:8080/cus/customerList";
		response = restTemplate.exchange(url, HttpMethod.GET, null, new ParameterizedTypeReference<List<CustomerDetails>>() {}
		);
		return response.getBody();
	}
	
	@GetMapping("customerDataById")
	public CustomerDetails getCustomerById(@RequestParam int id) {
		ResponseEntity<CustomerDetails> response = null;
		String url = "http://localhost:8080/cus/getCustomerById?id="+id;
	    response =	restTemplate.exchange(url, HttpMethod.GET, null, CustomerDetails.class);
	    return response.getBody();
		
	}
	
	@PostMapping("saveCustomerData")
	public CustomerDetails saveCustomerData(@RequestBody CustomerDetails customerDetails) {
		String url = "http://localhost:8080/cus/saveCustomer";
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		
		HttpEntity<CustomerDetails> entity = new HttpEntity<CustomerDetails>(customerDetails, headers);
		
		ResponseEntity<CustomerDetails> response = restTemplate.exchange(url, HttpMethod.POST, entity, CustomerDetails.class);
		
		return response.getBody();
		
	}
	
	@PutMapping("updateCustomers")
	public CustomerDetails updateCustomerData(@RequestBody CustomerDetails customerDetails) {
		
		String url = "http://localhost:8080/cus/updateCustomerRange";
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		
		HttpEntity<CustomerDetails> entity = new HttpEntity<CustomerDetails>(customerDetails, headers);
		ResponseEntity<CustomerDetails> response = restTemplate.exchange(url, HttpMethod.PUT, entity, CustomerDetails.class);
		return response.getBody();
		
	}
	
	@DeleteMapping("deleteCustomerById")
	public void deleteCustomerData(@RequestParam int id) {
		String url = "http://localhost:8080/cus/deleteCustomerById?id="+id;
		restTemplate.exchange(url, HttpMethod.DELETE, null, void.class);
		
	}
	
	
	
	

}
