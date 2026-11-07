package Project;

import java.util.*;

public class Main {
	public static void sortDoctorsBySalary(ArrayList<Doctor>doctors) {
		Collections.sort(doctors);
	}
	public static double calculateTotalpatientsBill(ArrayList<PatientBase>patients) {
		double total=0;
		for(int i=0;i<patients.size();i++)
			total+=patients.get(i).calculateBill();
		return total;
	}
	public static void  generateBill(PatientBase patient) {
		System.out.println("Name: "+patient.getName());
		System.out.println("ID: "+patient.getPatientId());
		System.out.println("Total Bill: "+patient.calculateBill());
	}
	public static void doctorInfo(Doctor doctor) {
		System.out.println("Name: "+doctor.getName());
		System.out.println("Department: "+doctor.getDepartment().getName());
		System.out.println("Salary: "+doctor.calculateSalary());
	}
	public static void main(String[]args) {
		Department d1= new Department("1","Orthopedics");
		Department d2= new Department("2","Cardiology");
		Department d3= new Department("3","Audiology");
		ArrayList<PatientBase> patients = new ArrayList<>();
		patients.add(new LongTermPatient("L1231", "Omar", 55, "Heart Disease", d2, 10,100));
		patients.add(new EmergencyPatient("E1225","Ahmad",25,"foot injury",d1,500));
		patients.add(new EmergencyPatient("E1214","Ibrahim",19,"hearing loss",d3,300));
		ArrayList<Doctor> doctors = new ArrayList<>();
		doctors.add(new Doctor("D001", "Dr.Ali", "Orthopedist", "Master", 10000, 15, 75, d1));
		doctors.add(new Doctor("D002", "Dr.Mohammed", "Cardiologist", "PhD", 15000, 10, 150, d2));
		ArrayList<HospitalService> hospitalServices = new ArrayList<>();
		hospitalServices.add(new HospitalService("X-ray", 200, patients.get(1)));
		hospitalServices.add(new HospitalService("MRI", 1000, patients.get(2)));
		hospitalServices.add(new HospitalService("Lab Tests", 400, patients.get(0)));
		patients.get(0).getServices().add(hospitalServices.get(2));
		patients.get(1).getServices().add(hospitalServices.get(0));
		patients.get(2).getServices().add(hospitalServices.get(1));
		System.out.println("Third Patient Info:");
		generateBill(patients.get(2));
		System.out.println("***********************************");
		Collections.sort(patients);
		sortDoctorsBySalary(doctors);
		for(int i=0;i<doctors.size();i++) {
			System.out.println("Doctor#"+(i+1)+" Info");
			doctorInfo(doctors.get(i));
			System.out.println("***********************************");
		}
		
		for(int i=0;i<patients.size();i++) {
//			System.out.println("Patient Name: "+patients.get(i).getName());
//			System.out.println("Patient age: "+patients.get(i).getAge());
			generateBill(patients.get(i));
			
			System.out.println("***********************************");
			
		}
		System.out.println("Total of Patients Bill: "+calculateTotalpatientsBill(patients));
	    
		for(int i=0;i<patients.size();i++) {
			if(patients.get(i) instanceof LongTermPatient)
				System.out.println(((LongTermPatient) patients.get(i)).getDaysAdmitted());
		}
		
		
		
		
	}
	

}
