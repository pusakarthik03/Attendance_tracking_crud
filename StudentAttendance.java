package com.codegnan.controller;

import com.codegnan.dto.Student;
import com.codegnan.exception.StudentNotFoundException;
import com.codegnan.service.AttendanceService;
import com.codegnan.service.AttendanceServiceimp;

public class StudentAttendance {

	public static void main(String[] args) {
		AttendanceService as=new AttendanceServiceimp();
//		as.addStudent(new Student(1,"ravi",true));
//		as.addStudent(new Student(2,"raghu",false));
//		as.addStudent(new Student(3,"umesh",true));
//		as.addStudent(new Student(4,"mani",false));
//		as.addStudent(new Student(5,"rekha",true));
//		System.out.println("\nAll students");
		
		
////		
//		System.out.println("======================");
//		for(Student s:as.getAllStudents()) {
//			System.out.println(s);
//		}
		
		
//		System.out.println("get student by id 4:");
//		try {
//			Student s=as.getStudentById(4);
//			System.out.println("found"+s);
//		} catch (StudentNotFoundException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}

//		System.out.println("\nupdate attendance for id 3:");
//		try {
//			as.updateStudent(new Student(3,"umesh",false));
//			System.out.println("Updated suucessfully");
//		} catch (StudentNotFoundException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		
//		System.out.println("\n deleted student with id 1");
//		try {
//			as.deleteStudent(5);
//			System.out.println("deleted successfully");
//		} catch (StudentNotFoundException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		System.out.println("\nAll student after update and delete");
		System.out.println("=============================");
		for(Student st:as.getAllStudents()) {
			System.out.println(st);
		}
	}

}
