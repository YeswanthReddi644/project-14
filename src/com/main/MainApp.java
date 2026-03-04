package com.main;
import java.util.Scanner;
import com.employeedao.EmployeeDAO;
import com.entity.Employee;
public class MainApp 
{
 public static void main(String[] args) throws Exception
 {
  Scanner sc = new Scanner(System.in);
  int choice;
  do
  {
   System.out.println("\n JDBC CRUD OPERATIONS ");
   System.out.println("1. Insert Employee");
   System.out.println("2. Get All Employee Details");
   System.out.println("3. Get Employee by ID");
   System.out.println("4. Update Employee Salary");
   System.out.println("5. Delete Employee");
   System.out.println("6. Exit");
   System.out.print("Enter your choice: ");
   choice = sc.nextInt();
   switch(choice)
   {
    case 1:
     Employee e = new Employee();
     System.out.print("Enter Employee ID: ");
     e.eid = sc.nextInt();
     System.out.print("Enter Employee Name: ");
     e.ename = sc.next();
     System.out.print("Enter Employee Salary: ");
     e.esal = sc.nextDouble();
     EmployeeDAO.insertData(e);
     break;
    case 2:
     EmployeeDAO.getAllEmployee();
     break;
    case 3:
     System.out.print("Enter Employee ID: ");
     EmployeeDAO.getEmployee(sc.nextInt());
     break;
    case 4:
     System.out.print("Enter Employee ID: ");
     int id = sc.nextInt();
     System.out.print("Enter New Salary: ");
     double sal = sc.nextDouble();
     EmployeeDAO.updateSalary(id, sal);
     break;
    case 5:
     System.out.print("Enter Employee ID: ");
     EmployeeDAO.deleteEmployee(sc.nextInt());
     break;
    case 6:
     System.out.println("Exiting Application");
     break;
    default:
     System.out.println("Invalid Choice");
   }
  }
  while(choice != 6);
  sc.close();
 }
}