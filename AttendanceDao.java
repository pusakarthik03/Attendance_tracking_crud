package com.codegnan.dao;

import java.util.List;

import com.codegnan.dto.Student;
import com.codegnan.exception.StudentNotFoundException;


public interface AttendanceDao {
	public void save(Student stu);
	public List<Student> findAll();
	public Student findById(int id)throws StudentNotFoundException;
	public void update(Student stu)throws StudentNotFoundException;
	public void deleteById(int id) throws StudentNotFoundException;

}
