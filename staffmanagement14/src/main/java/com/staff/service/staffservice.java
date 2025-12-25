package com.staff.service;

import java.util.List;

import com.staff.entity.Staff;

public interface staffservice {
	
	public List<Staff>getallstaff();
	public Staff addallstaff(Staff s);
	public Staff getstaffbyid(Long sid);
	public Staff updatestaffbyid(Long sid,Staff s);
	public String deletestaffbyid(Long sid);
	

}
