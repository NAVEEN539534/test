package com.staff.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.staff.entity.Staff;

public interface Staffrepository extends JpaRepository<Staff,Long> {

}
