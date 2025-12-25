package com.staff.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.staff.entity.Staff;
import com.staff.repository.Staffrepository;

@Service
public class Stsffimplementation implements staffservice  {
	
	@Autowired
	 private Staffrepository sr;
	public Stsffimplementation(Staffrepository sr) {
		super();
		this.sr = sr;
	}

	@Override
	public List<Staff> getallstaff() {
		// TODO Auto-generated method stub
	   return sr.findAll();
		
	}

	@Override
	public Staff addallstaff(Staff s) {
		// TODO Auto-generated method stub
		Staff s1=sr.save(s);
		return s1 ;
	}

	@Override
	public Staff getstaffbyid(Long sid) {
		// TODO Auto-generated method stub
		Staff s1=sr.findById(sid).get();
		return s1;
	}

	@Override
	public Staff updatestaffbyid(Long sid,Staff s) {
		// TODO Auto-generated method stub
		Staff s1=sr.findById(sid).get();
		s1.setSname(s.getSname());
		s1.setSal(s.getSal());
		return s1;
	}

	@Override
	public String deletestaffbyid(Long sid) {
		// TODO Auto-generated method stub
		sr.deleteById(sid);
		
		return "deleted";
	}

}
