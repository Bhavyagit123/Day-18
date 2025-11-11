package com.codegnan.oopexamples;

import java.util.Scanner;

public class AcademyAttendanceSystem {
	int id;
    String name;
   String status;
   public AcademyAttendanceSystem(int id,String name,String status)throws Exception{
   	if(id<=0) {
   		throw new Exception("Id must be positive");
   	}
   	if(name==null||name.trim().isEmpty()) {
   		throw new Exception("Name must not be empty or null");
   	}
   	if (!status.equalsIgnoreCase("present") && !status.equalsIgnoreCase("absent")) {
           throw new Exception("Status must be either Present or Absent");
   				
   	}
   	this.id=id;
   	this.name=name;
   	this.status=status;
   }
   public void displayAcademyAttendanceSystem() {
   System.out.println("ID:" +id+ ",Name:" +name+ ",Status:" +status);
   }
   public static void main(String[] args)throws Exception{
   	Scanner scanner=new Scanner(System.in);
   	int id=scanner.nextInt();
   	scanner.nextLine();
   	String name=scanner.nextLine();
   	String status=scanner.nextLine();
   	try {
   		AcademyAttendanceSystem a1=new AcademyAttendanceSystem(id,name,status);
   		a1.displayAcademyAttendanceSystem();
   	}catch(Exception e) {
   		System.out.println("Error:"+e.getMessage());
   	}
   	scanner.close();
   }

}
