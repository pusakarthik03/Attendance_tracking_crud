package com.codegnan.service;

import java.util.List;

import com.codegnan.dto.Student;
import com.codegnan.exception.StudentNotFoundException;

public interface AttendanceService {
	public void addStudent(Student stu);
	public Student getStudentById(int id)throws StudentNotFoundException;
	public void updateStudent(Student stu)throws StudentNotFoundException;
	public void deleteStudent(int id)throws StudentNotFoundException;
	List<Student> getAllStudents();

}
