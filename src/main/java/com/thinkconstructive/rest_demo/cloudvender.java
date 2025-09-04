package com.thinkconstructive.rest_demo;

import org.springframework.boot.autoconfigure.domain.EntityScan;





public class cloudvender
{
 private String  vendorId;
 private String  vendorName;
 private String  vendorAddress;
 private String  vendorPhone_No;
public String getVendorId() {
	return vendorId;
}
public void setVendorId(String vendorId) {
	this.vendorId = vendorId;
}
public String getVendorName() {
	return vendorName;
}
public void setVendorName(String vendorName) {
	this.vendorName = vendorName;
}
public String getVendorAddress() {
	return vendorAddress;
}
public void setVendorAddress(String vendorAddress) {
	this.vendorAddress = vendorAddress;
}
public String getVendorPhone_No() {
	return vendorPhone_No;
}
public void setVendorPhone_No(String vendorPhone_No) {
	this.vendorPhone_No = vendorPhone_No;
}
@Override
public String toString() {
	return "cloudvender [vendorId=" + vendorId + ", vendorName=" + vendorName + ", vendorAddress=" + vendorAddress
			+ ", vendorPhone_No=" + vendorPhone_No + "]";
}


public cloudvender(String vendorId, String vendorName, String vendorAddress, String vendorPhone_No) {
	super();
	this.vendorId = vendorId;
	this.vendorName = vendorName;
	this.vendorAddress = vendorAddress;
	this.vendorPhone_No = vendorPhone_No;
}
public void cloudvender1(String vendorId2, String vendorName2, String vendorAddress2, String vendorPhone_No2) {
	
}
 
 
}
