package com.hms;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Doctors {
	
	
	private Connection con;
	
	public Doctors(Connection con)
	{
		this.con = con;
	}
	
	public void viewDoctors()
	{
		String query = "select * from doctors";
		try
		{
			PreparedStatement preStm = con.prepareStatement(query);
			ResultSet resultSet = preStm.executeQuery();
			System.out.println("Doctors : ");
			System.out.println("+-----------+----------------------+--------------------+");
			System.out.println("| Doctor ID |        Name          |   Specialization   |");
			System.out.println("+-----------+----------------------+--------------------+");
			while(resultSet.next())
			{
				int id  = resultSet.getInt("id");
				String name = resultSet.getString("name");
				String specialization = resultSet.getString("specialization");
				System.out.printf("| %-9s | %-20s | %-18s |\n", "    " + id, "   "+ name, "   " + specialization);
				System.out.println("+-----------+----------------------+--------------------+");
			}
			

		} catch (SQLException e)
		{
			e.printStackTrace();
		}
		
	}
	
	public boolean getDoctorByID(int id)
	{
		String query = "select * from doctors where id = ?";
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
