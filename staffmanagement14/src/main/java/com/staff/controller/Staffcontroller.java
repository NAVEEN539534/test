package com.staff.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.staff.entity.Staff;
import com.staff.service.Stsffimplementation;

@RestController
@RequestMapping("/staff")
public class Staffcontroller {
	
	@Autowired
	private Stsffimplementation ss;

	public Staffcontroller(Stsffimplementation ss) {
		super();
		this.ss = ss;
	}
	@GetMapping("/get")
	public List<Staff>getallsatff()
	{
	return ss.getallstaff();
		
	}
	@PostMapping("/post")
	public ResponseEntity<Staff>addallstaff(@RequestBody Staff s)
	{
	 ss.addallstaff(s);
	 return new ResponseEntity<Staff>(HttpStatus.ACCEPTED);      
		
	}
	@GetMapping("getby{id}")
	public ResponseEntity<Staff>getstaffbyid(@PathVariable Long sid)
	{
		ss.getstaffbyid(sid);
		return new ResponseEntity<Staff>(HttpStatus.ACCEPTED);
	}
	@PutMapping("/update{id}")
	public ResponseEntity<Staff>updatestaffbyid(@PathVariable Long sid,@RequestBody Staff s)
	{
		ss.updatestaffbyid(sid, s);
		return new ResponseEntity<Staff>(HttpStatus.CONTINUE);
	}
	@DeleteMapping("/delete{id}")
	public String deletestaffbyid(@PathVariable Long sid)
	
	{
	 ss.deletestaffbyid( sid);
	 return "deleted";
	
	}

}
