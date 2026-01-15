package com.hms;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patient {
	
	private Connection con;
	private Scanner sc;
	
	public Patient(Connection con, Scanner sc)
	{
		this.con = con;
		this.sc = sc;
	}
	
	public void addPatient()
	{
		System.out.print("Enter Patient ID : ");
		int id = sc.nextInt();
		System.out.print("Enter Patient Name : ");
		String name = sc.next();
		System.out.print("Enter Patient Age : ");
		int age = sc.nextInt();
		System.out.print("Enter Patient Gender : ");
		String gender = sc.next();
		
		try {
			
			String query = "insert into patients (id, name, age, gender) values (?,?,?,?)";
			
			PreparedStatement preStm = con.prepareStatement(query);
			preStm.setInt(1, id);
			preStm.setString(2, name);
			preStm.setInt(3, age);
			preStm.setString(4, gender);
			
			int affectedRows = preStm.executeUpdate();
			
			if (affectedRows>0) {
				
				System.out.println("Patient Added Successfully!!");
			}
			else
			{
				System.out.println("Failed to add Patient!!");
			}
			
			
		} catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
	
	public void viewPatients()
	{
		String query = "select * from patients";
		try
		{
			PreparedStatement preStm = con.prepareStatement(query);
			ResultSet resultSet = preStm.executeQuery();
			System.out.println("Patients : ");
			System.out.println("+------------+----------------+------------+-------------+");
			System.out.println("| Patient ID |      Name      |     Age    |    Gender   |");
			System.out.println("+------------+----------------+------------+-------------+");
			while(resultSet.next())
			{
				int id  = resultSet.getInt("id");
				String name = resultSet.getString("name");
				int age = resultSet.getInt("age");
				String gender = resultSet.getString("gender");
				System.out.printf("| %-10s | %-14s | %-10s | %-11s |\n", "    " +id,"    " + name,"    " + age,"    " + gender);
				System.out.println("+------------+----------------+------------+-------------+");
			}
			

		} catch (SQLException e)
		{
			e.printStackTrace();
		}
		
	}
	
	public boolean getPatientByID(int id)
	{
		String query = "select * from patients where id = ?";
		try
		{
			PreparedStatement preStm = con.prepareStatement(query);
			preStm.setInt(1, id);
			ResultSet resultSet = preStm.executeQuery();
			if(resultSet.next())
			{
				return true;
				
			} else{
				
				return false;
			}
			
		} catch (SQLException e)
		{
			e.printStackTrace();
		}
		return false;
	}
}
