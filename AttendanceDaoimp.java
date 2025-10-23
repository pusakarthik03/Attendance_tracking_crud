package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.Util.DBConnectionUtil;
import com.codegnan.dto.Student;
import com.codegnan.exception.StudentNotFoundException;


public class AttendanceDaoimp implements AttendanceDao{
	public void save(Student stu) {
		String sql="insert into student(id,name,present) values(?,?,?)";
		try(Connection con=DBConnectionUtil.getConnection();
				PreparedStatement ps=con.prepareCall(sql)){
			ps.setInt(1, stu.getId());
			ps.setString(2, stu.getName());
			ps.setBoolean(3, stu.isPresent());
			ps.executeUpdate();
			System.out.println("Attendance saved:"+stu);
			
		}catch(SQLException e) {
			System.out.println("Save Failed:"+e.getMessage());
		}
	}

	@Override
	public List<Student> findAll() {
		List<Student>l=new ArrayList<>();
		String sql="select*from student";
		try(Connection con=DBConnectionUtil.getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				l.add(new Student(rs.getInt(1),
						rs.getString(2),
						rs.getBoolean(3)));
			}
		}catch(SQLException e) {
			System.out.println("fetch all records failed:"+e.getMessage());
		}
		return l;
	}

	@Override
	public Student findById(int id) throws StudentNotFoundException {
		String sql="select*from student where id=?";
		try(Connection con=DBConnectionUtil.getConnection();
		PreparedStatement ps=con.prepareStatement(sql)){
			ps.setInt(1, id);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				return new Student(rs.getInt(1),
						rs.getString(2),
						rs.getBoolean(3));
			}else {
				throw new StudentNotFoundException("Id not found:"+id);
			}
		}catch(SQLException e) {
			throw new StudentNotFoundException("Database error:"+e.getMessage());
		}
		
	}

	@Override
	public void update(Student stu) throws StudentNotFoundException {
		String sql="update student set name=?,present=? where id=?";
		try(Connection con=DBConnectionUtil.getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			ps.setString(1, stu.getName());
			ps.setBoolean(2, stu.isPresent());
			ps.setInt(3, stu.getId());
			int rowsAffected=ps.executeUpdate();
			if(rowsAffected==0) {
				throw new StudentNotFoundException("id not found for update:"+stu.getId());
			}else {
				System.out.println("Updated:"+stu);
			}
		}catch(SQLException e) {
			System.out.println("updation failed:"+e.getMessage());
		}
		
	}

	@Override
	public void deleteById(int id) throws StudentNotFoundException {
		String sql="delete from student where id=?";
		try(Connection con=DBConnectionUtil.getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			ps.setInt(1, id);
			int ra=ps.executeUpdate();
			if(ra==0) {
				throw new StudentNotFoundException("id not found for deletion:"+id);
			}else {
				System.out.println("deleted id:"+id);
			}
		}catch(SQLException e) {
			System.out.println("deletion  failed:"+e.getMessage());
		}
	}

}
