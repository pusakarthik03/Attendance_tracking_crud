package com.codegnan.service;

import java.util.ArrayList;
import java.util.List;

import com.codegnan.dao.AttendanceDaoimp;
import com.codegnan.dto.Student;
import com.codegnan.exception.StudentNotFoundException;

public class AttendanceServiceimp  implements AttendanceService{
	AttendanceDaoimp ad=new AttendanceDaoimp();
	
	@Override
	public void addStudent(Student stu) {
		ad.save(stu);
		
		
	}

	@Override
	public Student getStudentById(int id) throws StudentNotFoundException {
		return ad.findById(id);
	}

	@Override
	public void  updateStudent(Student stu) throws StudentNotFoundException {
		 ad.update(stu);
	}

	@Override
	public void deleteStudent(int id) throws StudentNotFoundException {
		ad.deleteById(id);;
		
	}

	@Override
	public List<Student> getAllStudents() {
		return ad.findAll();
	}
	

}
