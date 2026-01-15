package com.hms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class HospitalManagementSystem {

	public static final String url = "jdbc:postgresql://localhost:5432/hospital";
	private static final String username = "postgres";
	private static final String password = "root";
	
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		try {
			Class.forName("org.postgresql.Driver");
			Connection con  = DriverManager.getConnection(url, username, password);
			Patient p = new Patient(con, sc);
			Doctors d = new Doctors(con);
			while(true)
			{
				System.out.println("<> ! <> HOSPITAL MANAGEMENT SYSTEM <> ! <>");
				System.out.println("1. Add Patient");
				System.out.println("2. View Patient");
				System.out.println("3. View Doctors");
				System.out.println("4. Book Appointment");
				System.out.println("5. Exit");
				System.out.print("Enter your Choice : ");
				int choice = sc.nextInt();
				
				switch(choice)
				{
					case 1:
						//Add Patient
						System.out.println();
						System.out.println("To Add Patients Enter Below!");
						p.addPatient();
						System.out.println();
						break;

					case 2:
						//View Patient
						System.out.println();
						p.viewPatients();
						System.out.println();
						break;

					case 3:
						//View Doctors
						System.out.println();
						d.viewDoctors();
						System.out.println();
						break;

					case 4:
						//Book Appointment
						System.out.println();
						bookAppointment(p, d, con, sc);
						System.out.println();
						break;

					case 5:
						System.out.println("Thank You For Using Hospital Management System :)");
						return;
					default:
						System.out.println("Please Enter valid Choice!!!");
						break;
						
				}
				
				
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void bookAppointment(Patient patient, Doctors doctor, Connection con, Scanner sc)
	{
		System.out.print("Enter Appointment ID : ");
		int id = sc.nextInt();
		System.out.print("Enter Patient ID : ");
		int patientId = sc.nextInt();
		System.out.print("Enter Doctor ID : ");
		int doctorId = sc.nextInt();
		System.out.print("Enter appointment date (YYYY-MM-DD): ");
		String appointmentDate = sc.next();
		
		if(patient.getPatientByID(patientId) && doctor.getDoctorByID(doctorId))
		{
			if(checkDoctorAvailability(doctorId, appointmentDate, con))
			{
				String appointmentQuery = "insert into appointments (id, patient_id, doctor_id, appointment_date) values (?,?,?,?)";
				try
				{
					PreparedStatement preStm = con.prepareStatement(appointmentQuery);
					preStm.setInt(1, id);
					preStm.setInt(2, patientId);
					preStm.setInt(3, doctorId);
					preStm.setString(4, appointmentDate);
					int rowsAffected = preStm.executeUpdate();
					if(rowsAffected>0)
					{
						System.out.println("Appointment Booked!");
					}
					else
					{
						System.out.println("Failed to Book Appointment!");
					}
					
				} catch (SQLException e)
				{
					e.printStackTrace();
				}
			}
			else
			{
				System.out.println("Doctor not avaliable on this date!!");
			}
			
		}
		else
		{
			System.out.println("Either doctor or patient doesn't exist!!");
		}
		
		
	}
	
	public static boolean checkDoctorAvailability(int doctorId, String appointmentDate, Connection con)
	{
		String query = "select count(*) from appointments where doctor_id = ? AND appointment_date = ?";
		try
		{
			PreparedStatement preStm = con.prepareStatement(query);
			preStm.setInt(1, doctorId);
			preStm.setString(2, appointmentDate);
			ResultSet resSet = preStm.executeQuery();
			if(resSet.next())
			{
				int count = resSet.getInt(1);
				
				if(count == 0)
				{
					return true;
				}
				else
				{
					return false;
				}
			}
		} catch (SQLException e)
		{
			e.printStackTrace();
		}
		
		return false;
	}

}
