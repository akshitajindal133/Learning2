package com.springcore.stereotype;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("Ob")
public class Student {
	@Value("Ram")
	private String studentName;
	@Value("Delhi")
	private String city;
	@Value("#{temp}")
	private List<String> addreses;
	public List<String> getAddreses() {
		return addreses;
	}
	public void setAddreses(List<String> addreses) {
		this.addreses = addreses;
	}
	public String getstudentNameString(){
	return studentName;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	@Override
	public String toString() {
		return "Student [studentName=" + studentName + ", city=" + city + "]";
	}

}
