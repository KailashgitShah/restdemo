package com.thinkconstructive.rest_demo;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cloudvendor")
public class ControllerCloudApiServices {
	cloudvender Cloudvender;
	
	@GetMapping("{vendorId}")
	public cloudvender getCloudvedorDetails(String vendorId) {
		//return  new cloudvender("C1","vendor1","address1","xxxxx");
		return Cloudvender;
	}
	
	
	@PostMapping
	public  String  createCloudvedorDetails(@RequestBody cloudvender CloudvendorID) {
		this.Cloudvender=CloudvendorID;
		return "cloud vendor created Sucessfully";
	}
	
	
	@PutMapping
	public String updateCloudvedorDetails(@RequestBody cloudvender CloudvendorUP) {
		this.Cloudvender=CloudvendorUP;
		return "cloud vendor update  Sucessfully";
	}
	@DeleteMapping("{vendorId}")
	public String DeleteCloudvedorDetails(String vendorId) {
		this.Cloudvender=null;
		return "cloud vendor deleted  Sucessfully";
	}
}
