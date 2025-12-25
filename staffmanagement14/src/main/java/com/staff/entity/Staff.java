package com.staff.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Staff {
	@Id
	private Long sid;
	@Column
	private String sname;
	@Column
	private int sal;
	public Staff(Long sid, String sname, int sal) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.sal = sal;
	}
	public Long getSid() {
		return sid;
	}
	public void setSid(Long sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public int getSal() {
		return sal;
	}
	public void setSal(int sal) {
		this.sal = sal;
	}
	@Override
	public String toString() {
		return "Staff [sid=" + sid + ", sname=" + sname + ", sal=" + sal + "]";
	}
	

}
