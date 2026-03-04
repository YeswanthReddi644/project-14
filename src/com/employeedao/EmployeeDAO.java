package com.employeedao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.database.Dbconnection;
import com.entity.Employee;
public class EmployeeDAO 
{
 
 public static void insertData(Employee e1) throws Exception
 {
  Connection con = Dbconnection.getConnection();
  PreparedStatement ps =con.prepareStatement("insert into employee values(?,?,?)");
  ps.setInt(1, e1.eid);
  ps.setString(2, e1.ename);
  ps.setDouble(3, e1.esal);
  ps.executeUpdate();
  System.out.println("Data inserted Successfully");
 }
 public static void getAllEmployee() throws Exception
 {
  Connection con = Dbconnection.getConnection();
  PreparedStatement ps =con.prepareStatement("select * from employee");
  ResultSet rs = ps.executeQuery();
  System.out.println("\nEmployee Details:");
  System.out.println("EID\tENAME\tESALARY");
  while(rs.next())
  {
   
   System.out.println(rs.getInt("eid") + "\t" +rs.getString("ename") + "\t" +rs.getDouble("esal"));
  }  
 }

 public static void getEmployee(int eid) throws Exception
 {
  Connection con = Dbconnection.getConnection();
  PreparedStatement ps =con.prepareStatement("select * from employee where eid=?");
  ps.setInt(1, eid);
  ResultSet rs = ps.executeQuery();
  System.out.println("EID\tENAME\tESALARY");
  while(rs.next())
  {
   
   System.out.println(rs.getInt("eid") + "\t" +rs.getString("ename") + "\t" +rs.getDouble("esal"));
  }
 }
 public static void updateSalary(int eid, double salary) throws Exception
 {
  Connection con = Dbconnection.getConnection();
  PreparedStatement ps =con.prepareStatement("update employee set esal=? where eid=?");
  ps.setDouble(1, salary);
  ps.setInt(2, eid);
  ps.executeUpdate();
  System.out.println("Salary Updated Successfully");  
 }
 public static void deleteEmployee(int eid) throws Exception
 {
  Connection con = Dbconnection.getConnection();
  PreparedStatement ps =con.prepareStatement("delete from employee where eid=?");
  ps.setInt(1, eid);
  ps.executeUpdate();
  System.out.println("Employee Deleted Successfully");
 
 }
}